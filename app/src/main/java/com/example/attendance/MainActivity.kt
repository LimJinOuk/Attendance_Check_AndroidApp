package com.example.attendance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.attendance.vm.MainViewModel
import com.example.attendance.vm.Mode
import com.example.attendance.ui.AdminScreen
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { AppNav() } }
    }
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "main") {
        composable("main") {
            MainScreen(onGoAdmin = { nav.navigate("admin") })
        }
        composable("admin") {
            AdminScreen(onBack = { nav.popBackStack() })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(onGoAdmin: () -> Unit, vm: MainViewModel = viewModel()) {
    val state by vm.state.collectAsState()

    var input by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val scope = rememberCoroutineScope()

    // ✅ 디바운스/중복 방지 상태
    var debounceJob by remember { mutableStateOf<Job?>(null) }
    var lastProcessedSerial by remember { mutableStateOf("") }
    var lastProcessedAt by remember { mutableStateOf(0L) }

    val DEBOUNCE_MS = 350L
    val DUP_COOLDOWN_MS = 1500L

    fun normalizeSerial(raw: String): String {
        // 개행/탭 등 제거 + 양끝 공백 제거
        return raw
            .replace("\r", "")
            .replace("\n", "")
            .replace("\t", "")
            .trim()
    }

    fun shouldIgnoreDuplicate(serial: String): Boolean {
        val now = System.currentTimeMillis()
        val dup = (serial == lastProcessedSerial) && (now - lastProcessedAt <= DUP_COOLDOWN_MS)
        if (!dup) {
            lastProcessedSerial = serial
            lastProcessedAt = now
        }
        return dup
    }

    fun processSerial(rawSerial: String) {
        val serial = normalizeSerial(rawSerial)
        if (serial.isEmpty()) return
        if (shouldIgnoreDuplicate(serial)) return

        // 입력창 비우고 처리
        input = ""
        vm.onCardScanned(serial) {
            // 관리자 인증 성공 시 이동
            onGoAdmin()
        }

        // 처리 후 다시 포커스
        scope.launch {
            delay(50)
            focusRequester.requestFocus()
        }
    }

    fun scheduleDebounce() {
        debounceJob?.cancel()
        val snapshot = input
        debounceJob = scope.launch {
            delay(DEBOUNCE_MS)
            // 디바운스 시점에 값이 그대로면 확정 처리
            if (input == snapshot) {
                processSerial(input)
            }
        }
    }

    // ✅ 최초 진입 시 포커스
    LaunchedEffect(Unit) { focusRequester.requestFocus() }

    Scaffold(
        topBar = { TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.jemin),
                        contentDescription = "제민병원 로고",
                        modifier = Modifier
                            .size(64.dp)
                            .padding(end = 8.dp)
                    )

                    Column {
                        Text(
                            text = "제민병원 출퇴근 기록 어플",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        ) }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        vm.setMode(Mode.CHECKIN)
                        scope.launch { delay(50); focusRequester.requestFocus() }
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("출근") }

//                Button(
//                    onClick = {
//                        vm.setMode(Mode.CHECKOUT)
//                        scope.launch { delay(50); focusRequester.requestFocus() }
//                    },
//                    modifier = Modifier.weight(1f)
//                ) { Text("퇴근") }
            }

            OutlinedButton(
                onClick = {
                    vm.setMode(Mode.ADMIN)
                    scope.launch { delay(50); focusRequester.requestFocus() }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("관리자") }

            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("상태", style = MaterialTheme.typography.titleMedium)
                    Text(state.statusText)
                    if (state.lastCard.isNotBlank()) Text("최근 카드: ${state.lastCard}")
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = { new ->
                    input = new

                    // ✅ Enter를 보내는 리더면 즉시 확정
                    if (new.contains("\n") || new.contains("\r")) {
                        val serial = new.substringBefore("\n").substringBefore("\r")
                        processSerial(serial)
                        return@OutlinedTextField
                    }

                    // ✅ Enter가 없는 리더면 디바운스로 확정
                    scheduleDebounce()
                },
                label = { Text("카드 입력(자동)") },
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequester),
                singleLine = true,
                enabled = !state.isBusy,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = { processSerial(input) }
                )
            )

            if (state.isBusy) {
                Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                    CircularProgressIndicator()
                    Spacer(Modifier.width(12.dp))
                    Text("처리 중...")
                }
            }

            Spacer(Modifier.weight(1f))
            Text("팁: 카드 태그 전에 출근/퇴근/관리자 모드를 먼저 누르세요.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

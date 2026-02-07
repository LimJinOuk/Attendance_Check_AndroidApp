package com.example.attendance.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.attendance.vm.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(onBack: () -> Unit, vm: AdminViewModel = viewModel()) {
    val state by vm.state.collectAsState()

    // ✅ 직원 검색어
    var query by remember { mutableStateOf("") }

    // ✅ 직원 목록 최초 로드
    LaunchedEffect(Unit) { vm.loadEmployees() }

    // ✅ 검색 필터 (이름 포함)
    val filteredEmployees = remember(state.employees, query) {
        val q = query.trim()
        if (q.isEmpty()) state.employees
        else state.employees.filter { it.employee.contains(q, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("관리자") },
                navigationIcon = { TextButton(onClick = onBack) { Text("뒤로") } },
                actions = {
                    TextButton(onClick = { vm.loadEmployees() }) { Text("새로고침") }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (state.isLoading) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator()
                    Spacer(Modifier.width(12.dp))
                    Text("불러오는 중...")
                }
            }

            state.error?.let { Text("오류: $it", color = MaterialTheme.colorScheme.error) }

            // ✅ 검색창
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("직원 검색") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
            )

            Text("직원 목록", style = MaterialTheme.typography.titleMedium)

            Card(Modifier.fillMaxWidth()) {
                val list = filteredEmployees
                when {
                    state.employees.isEmpty() -> {
                        Column(Modifier.padding(16.dp)) { Text("직원이 없습니다.") }
                    }
                    list.isEmpty() -> {
                        Column(Modifier.padding(16.dp)) { Text("검색 결과가 없습니다.") }
                    }
                    else -> {
                        LazyColumn(Modifier.heightIn(max = 260.dp)) {
                            items(list, key = { it.id }) { emp ->
                                val selected = state.selectedEmployee?.id == emp.id
                                Row(
                                    Modifier
                                        .fillMaxWidth()
                                        .clickable { vm.selectEmployee(emp) }
                                        .padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("${emp.employee} (ID: ${emp.id})")
                                    if (selected) Text("선택됨")
                                }
                                HorizontalDivider()
                            }
                        }
                    }
                }
            }

            Text(
                "출퇴근 기록" + (state.selectedEmployee?.let { " - ${it.employee}" } ?: ""),
                style = MaterialTheme.typography.titleMedium
            )

            Card(Modifier.fillMaxWidth().weight(1f, fill = true)) {
                when {
                    state.selectedEmployee == null -> {
                        Column(Modifier.padding(16.dp)) { Text("직원을 선택하세요.") }
                    }
                    state.logs.isEmpty() -> {
                        Column(Modifier.padding(16.dp)) { Text("기록이 없습니다.") }
                    }
                    else -> {
                        LazyColumn {
                            items(state.logs) { log ->
                                Column(Modifier.fillMaxWidth().padding(14.dp)) {
                                    Text("출근: ${log.checkIn ?: "-"}")
                                    Text("퇴근: ${log.checkOut ?: "-"}")
                                }
                                HorizontalDivider()
                            }
                        }
                    }
                }
            }
        }
    }
}

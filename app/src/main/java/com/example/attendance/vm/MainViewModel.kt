package com.example.attendance.vm


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendance.model.CardReq
import com.example.attendance.network.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.attendance.model.AdminAuthResult

enum class Mode { NONE, CHECKIN, CHECKOUT, ADMIN }

data class UiState(
    val mode: Mode = Mode.NONE,
    val statusText: String = "모드를 선택하세요",
    val lastCard: String = "",
    val isBusy: Boolean = false
)

class MainViewModel : ViewModel() {
    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun setMode(mode: Mode) {
        _state.value = _state.value.copy(
            mode = mode,
            statusText = when (mode) {
                Mode.CHECKIN -> "출근 처리: 카드 태그하세요"
                Mode.CHECKOUT -> "퇴근 처리: 카드 태그하세요"
                Mode.ADMIN -> "관리자 인증: 관리자 카드 태그하세요"
                else -> "모드를 선택하세요"
            }
        )
    }

    fun onCardScanned(cardSerial: String, onAdminSuccess: () -> Unit) {
        val serial = cardSerial.trim()
        if (serial.isEmpty()) return

        val mode = _state.value.mode
        _state.value = _state.value.copy(isBusy = true, lastCard = serial)

        viewModelScope.launch {
            try {
                when (mode) {
                    Mode.CHECKIN -> {
                        val res = ApiClient.api.checkIn(CardReq(serial))
                        _state.value = _state.value.copy(
                            isBusy = false,
                            statusText = if (res.ok) "✅ 출근 기록 완료" else "❌ 출근 실패: ${res.message ?: "오류"}"
                        )
                    }
                    Mode.CHECKOUT -> {
                        val res = ApiClient.api.checkOut(CardReq(serial))
                        _state.value = _state.value.copy(
                            isBusy = false,
                            statusText = if (res.ok) "✅ 퇴근 기록 완료" else "❌ 퇴근 실패: ${res.message ?: "오류"}"
                        )
                    }
                    Mode.ADMIN -> {
                        val res = ApiClient.api.adminAuth(CardReq(serial))
                        if (res.ok) {
                            _state.value = _state.value.copy(
                                isBusy = false,
                                statusText = "✅ 관리자 인증 성공"
                            )
                            onAdminSuccess()
                        } else {
                            _state.value = _state.value.copy(
                                isBusy = false,
                                statusText = "❌ 관리자 인증 실패: ${res.message ?: "권한 없음"}"
                            )
                        }
                    }
                    else -> {
                        _state.value = _state.value.copy(
                            isBusy = false,
                            statusText = "먼저 출근/퇴근/관리자 모드를 선택하세요"
                        )
                    }
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isBusy = false,
                    statusText = "❌ 통신 오류: ${e.message}"
                )
            }
        }
    }
}
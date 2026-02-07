package com.example.attendance.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendance.model.AttendanceLogItem
import com.example.attendance.model.EmployeeItem
import com.example.attendance.network.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AdminUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val employees: List<EmployeeItem> = emptyList(),
    val selectedEmployee: EmployeeItem? = null,
    val logs: List<AttendanceLogItem> = emptyList()
)

class AdminViewModel : ViewModel() {
    private val _state = MutableStateFlow(AdminUiState())
    val state: StateFlow<AdminUiState> = _state

    fun loadEmployees() {
        _state.value = _state.value.copy(isLoading = true, error = null)
        viewModelScope.launch {
            try {
                val list = ApiClient.api.employees()
                _state.value = _state.value.copy(isLoading = false, employees = list)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message ?: "직원 목록 조회 실패")
            }
        }
    }

    fun selectEmployee(emp: EmployeeItem) {
        _state.value = _state.value.copy(selectedEmployee = emp, logs = emptyList(), error = null)
        loadLogs(emp.id)
    }

    private fun loadLogs(employeeId: Long) {
        _state.value = _state.value.copy(isLoading = true, error = null)
        viewModelScope.launch {
            try {
                val list = ApiClient.api.attendanceLogs(employeeId)
                _state.value = _state.value.copy(isLoading = false, logs = list)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message ?: "출퇴근 기록 조회 실패")
            }
        }
    }
}

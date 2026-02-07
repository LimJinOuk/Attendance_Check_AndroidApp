package com.example.attendance.model

data class EmployeeItem(
    val id: Long,
    val employee: String
)

data class AttendanceLogItem(
    val checkIn: String?,
    val checkOut: String?
)

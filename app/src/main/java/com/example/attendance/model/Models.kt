package com.example.attendance.model

data class CardReq(val cardSerial: String)

data class ApiResult(
    val ok: Boolean,
    val message: String? = null
)

data class AdminAuthResult(
    val ok: Boolean,
    val message: String? = null
)


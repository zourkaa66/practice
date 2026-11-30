package com.zainab.library.service

import com.zainab.library.dto.HealthStatus

interface HealthCheck {
    suspend fun check(): HealthStatus
}

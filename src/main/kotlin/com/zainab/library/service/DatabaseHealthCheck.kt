package com.zainab.library.service

import com.zainab.library.dto.HealthStatus
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.sql.SQLException

private val logger = KotlinLogging.logger {}
private const val HEALTH_QUERY = "SELECT 1"
private const val HEALTH_QUERY_TIMEOUT_SECONDS = 2

class DatabaseHealthCheck(
    private val database: Database,
) : HealthCheck {
    override suspend fun check(): HealthStatus =
        try {
            newSuspendedTransaction(Dispatchers.IO, database) {
                queryTimeout = HEALTH_QUERY_TIMEOUT_SECONDS
                exec(HEALTH_QUERY)
            }
            HealthStatus.UP
        } catch (e: SQLException) {
            logger.warn(e) { "Database health check failed" }
            HealthStatus.DOWN
        }
}

package com.zainab.library.config

import io.ktor.server.config.ApplicationConfig

object ConfigurationProvider {
    private const val APP_NAME_KEY = "app.name"
    private const val DB_URL_KEY = "app.database.url"
    private const val DB_USER_KEY = "app.database.user"
    private const val DB_PASSWORD_KEY = "app.database.password"
    private const val DB_POOL_KEY = "app.database.maxPoolSize"
    private const val DB_TIMEOUT_KEY = "app.database.connectionTimeoutMs"

    fun load(config: ApplicationConfig): AppConfig =
        AppConfig(
            name = config.requireString(APP_NAME_KEY),
            database = loadDatabaseConfig(config),
        )

    private fun loadDatabaseConfig(config: ApplicationConfig): DatabaseConfig =
        DatabaseConfig(
            url = config.requireString(DB_URL_KEY),
            user = config.requireString(DB_USER_KEY),
            password = config.requireString(DB_PASSWORD_KEY),
            maxPoolSize = config.requireInt(DB_POOL_KEY),
            connectionTimeoutMs = config.requireLong(DB_TIMEOUT_KEY),
        )

    private fun ApplicationConfig.requireString(key: String): String =
        propertyOrNull(key)?.getString()?.takeIf { it.isNotBlank() }
            ?: throw IllegalArgumentException("Missing required config '$key'")

    private fun ApplicationConfig.requireInt(key: String): Int {
        val value = requireString(key)
        return value.toIntOrNull() ?: throw IllegalArgumentException("Config '$key' must be a valid integer")
    }

    private fun ApplicationConfig.requireLong(key: String): Long {
        val value = requireString(key)
        return value.toLongOrNull()
            ?: throw IllegalArgumentException("Config '$key' must be a valid long")
    }
}

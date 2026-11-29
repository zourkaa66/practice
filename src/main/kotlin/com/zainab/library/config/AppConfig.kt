package com.zainab.library.config

/** Typed application settings, loaded once from application.conf. */
data class AppConfig(
    val name: String,
    val database: DatabaseConfig,
)

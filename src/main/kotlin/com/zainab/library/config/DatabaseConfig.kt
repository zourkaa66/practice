package com.zainab.library.config

data class DatabaseConfig(
    val url: String,
    val user: String,
    val password: String,
    val maxPoolSize: Int,
    val connectionTimeoutMs: Long,
) {
    override fun toString(): String =
        "DatabaseConfig(url=$url, user=$user, password=***, maxPoolSize=$maxPoolSize, " +
            "connectionTimeoutMs=$connectionTimeoutMs)"
}

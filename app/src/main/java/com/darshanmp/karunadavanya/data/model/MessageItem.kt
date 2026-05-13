package com.darshanmp.karunadavanya.data.model

data class MessageItem(
    val text: String,
    val isUser: Boolean,
    val isError: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

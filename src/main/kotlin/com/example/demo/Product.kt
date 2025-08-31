package com.example.demo


import java.time.LocalDateTime
import java.util.UUID

data class Product(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val createdDate: String = LocalDateTime.now().toLocalDate().toString(),
    val updateDate: String = LocalDateTime.now().toLocalDate().toString(),
)
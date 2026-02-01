package com.example.kotlinbackend.model

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class User(

    @field:NotBlank(message = "Name tidak boleh kosong")
    val name: String,

    @field:Min(value = 18, message = "Umur minimal 18 tahun")
    val age: Int
)
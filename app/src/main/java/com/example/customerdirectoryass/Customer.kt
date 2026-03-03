package com.example.customerdirectoryass

import java.io.Serializable

data class Customer(
    val name: String,
    val city: String,
    val phone: String,
    val email: String,
    val website: String
) : Serializable

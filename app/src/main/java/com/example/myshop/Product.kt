package com.example.myshop
data class Product(
    val id: Int,
    val name: String,
    val image: Int, // resource id
    val price: Double,
    val description: String
)
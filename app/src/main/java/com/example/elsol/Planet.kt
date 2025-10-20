package com.example.elsol

data class Planet(
    val name: String,
    val diameter: Double,
    val sunDistance: Double,
    val density: Int
) {
    override fun toString(): String {
        return name
    }
}

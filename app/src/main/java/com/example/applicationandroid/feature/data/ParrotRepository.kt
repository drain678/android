package com.example.applicationandroid.feature.data

data class ParrotDto(
    val id: Int,
    val name: String,
    val price: Int
)

class ParrotRepository {

    fun fetchParrots(): List<ParrotDto> {
        return listOf(
            ParrotDto(1, "Ара", 15000),
            ParrotDto(2, "Какаду", 25000),
            ParrotDto(3, "Волнистый попугай", 3000),
            ParrotDto(4, "Жако", 20000)
        )
    }
}

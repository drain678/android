package com.example.applicationandroid.feature.ui

import com.example.applicationandroid.feature.domain.ParrotDomain

data class ParrotUiState(
    val isLoading: Boolean = false,
    val parrots: List<ParrotUi> = emptyList(),
    val error: String? = null
)

data class ParrotUi(
    val id: Int,
    val displayName: String,
    val displayPrice: String
)

fun ParrotDomain.toUi(): ParrotUi {
    return ParrotUi(
        id = id,
        displayName = name,
        displayPrice = "$price ₽"
    )
}

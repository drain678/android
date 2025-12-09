package com.example.applicationandroid.feature.domain

import com.example.applicationandroid.feature.data.ParrotRepository

class GetParrotsUseCase(
    private val repository: ParrotRepository
) {
    operator fun invoke(): List<ParrotDomain> {
        return repository.fetchParrots().map {
            ParrotDomain(
                id = it.id,
                name = it.name,
                price = it.price / 100.0
            )
        }
    }
}

class FilterParrotsByPriceUseCase {
    operator fun invoke(
        parrots: List<ParrotDomain>,
        minPrice: Double
    ): List<ParrotDomain> {
        return parrots.filter { it.price >= minPrice }
    }
}

class SortParrotsUseCase {
    operator fun invoke(
        parrots: List<ParrotDomain>,
        ascending: Boolean = true
    ): List<ParrotDomain> {
        return if (ascending) {
            parrots.sortedBy { it.price }
        } else {
            parrots.sortedByDescending { it.price }
        }
    }
}

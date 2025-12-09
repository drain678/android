package com.example.applicationandroid.feature.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applicationandroid.feature.data.ParrotRepository
import com.example.applicationandroid.feature.domain.FilterParrotsByPriceUseCase
import com.example.applicationandroid.feature.domain.GetParrotsUseCase
import com.example.applicationandroid.feature.domain.SortParrotsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers


class ParrotViewModel : ViewModel() {

    private val repository = ParrotRepository()
    private val getParrotsUseCase = GetParrotsUseCase(repository)
    private val filterUseCase = FilterParrotsByPriceUseCase()
    private val sortUseCase = SortParrotsUseCase()

    private val _uiState = MutableStateFlow(ParrotUiState(isLoading = true))
    val uiState: StateFlow<ParrotUiState> = _uiState

    init {
        loadParrots()
    }

    private fun loadParrots() {
        viewModelScope.launch(Dispatchers.IO) { // <- Перенесли на фоновый поток
            try {
                val parrots = getParrotsUseCase()
                val filtered = filterUseCase(parrots, minPrice = 100.0)
                val sorted = sortUseCase(filtered, ascending = true)

                _uiState.value = ParrotUiState(
                    isLoading = false,
                    parrots = sorted.map { it.toUi() }
                )
            } catch (e: Exception) {
                _uiState.value = ParrotUiState(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
}

package ru.ivanov.techjob.presentation.main

import ru.ivanov.techjob.domain.model.Person

sealed class MainUiState {
    object Loading : MainUiState()
    data class Success(val people: List<Person>) : MainUiState()
    data class Error(val message: String) : MainUiState()
}
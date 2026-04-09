package ru.ivanov.techjob.presentation.detail

import ru.ivanov.techjob.domain.model.PersonDetail

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val detail: PersonDetail) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}
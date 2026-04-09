package ru.ivanov.techjob.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.ivanov.techjob.data.model.Resource
import ru.ivanov.techjob.domain.usecase.GetPersonDetailUseCase
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getPersonDetail: GetPersonDetailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadPersonDetails(personId: String) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading

            val result = getPersonDetail(personId)
            _uiState.value = when (result) {
                is Resource.Success -> DetailUiState.Success(result.data)
                is Resource.Error -> DetailUiState.Error(result.message)
                is Resource.Loading -> DetailUiState.Loading
            }
        }
    }
}
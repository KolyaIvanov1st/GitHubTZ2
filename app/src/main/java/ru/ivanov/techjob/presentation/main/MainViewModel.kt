package ru.ivanov.techjob.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.ivanov.techjob.data.model.Resource
import ru.ivanov.techjob.domain.model.Person
import ru.ivanov.techjob.domain.usecase.GetAllPeopleUseCase
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getAllPeople: GetAllPeopleUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MainUiState>(MainUiState.Loading)
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val filteredPeople: StateFlow<List<Person>> =
        combine(_uiState, _searchQuery) { state, query ->
            when (state) {
                is MainUiState.Success -> {
                    if (query.isEmpty()) state.people
                    else state.people.filter {
                        it.name.contains(query, ignoreCase = true)
                    }
                }
                else -> emptyList()
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadPeople()
    }

    fun loadPeople() {
        viewModelScope.launch {
            getAllPeople().collect { resource ->
                _uiState.value = when (resource) {
                    is Resource.Success -> MainUiState.Success(resource.data)
                    is Resource.Error -> MainUiState.Error(resource.message)
                    is Resource.Loading -> MainUiState.Loading
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun retry() {
        loadPeople()
    }
}
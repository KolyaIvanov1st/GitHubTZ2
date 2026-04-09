package ru.ivanov.techjob.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.ivanov.techjob.domain.model.Film
import ru.ivanov.techjob.domain.model.PersonDetail
import ru.ivanov.techjob.presentation.components.ErrorState
import ru.ivanov.techjob.presentation.components.FilmCard
import ru.ivanov.techjob.presentation.components.InfoCard
import ru.ivanov.techjob.presentation.components.LoadingState

@Composable
fun DetailScreen(
    personId: String,
    viewModel: DetailViewModel = hiltViewModel(),
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Load data when screen opens
    LaunchedEffect(personId) {
        viewModel.loadPersonDetails(personId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Character Details") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        when (val state = uiState) {
            is DetailUiState.Loading -> {
                LoadingState(modifier = Modifier.fillMaxSize().padding(paddingValues))
            }

            is DetailUiState.Success -> {
                DetailContent(
                    detail = state.detail,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(16.dp)
                )
            }

            is DetailUiState.Error -> {
                ErrorState(
                    message = state.message,
                    onRetry = { viewModel.loadPersonDetails(personId) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
        }
    }
}

@Composable
fun DetailContent(
    detail: PersonDetail,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Name header
        item {
            Text(
                text = detail.person.name,
                style = MaterialTheme.typography.headlineMedium
            )
        }

        // Basic info cards
        item { InfoCard("Birth Year", detail.person.birth_year.ifEmpty { "Unknown" }) }
        item { InfoCard("Height", "${detail.person.height} cm") }
        item { InfoCard("Mass", "${detail.person.mass} kg") }
        item { InfoCard("Gender", detail.person.gender.capitalize(Locale.current)) }
        item { InfoCard("Hair Color", detail.person.hair_color.ifEmpty { "Unknown" }) }
        item { InfoCard("Eye Color", detail.person.eye_color.ifEmpty { "Unknown" }) }
        item { InfoCard("Skin Color", detail.person.skin_color.ifEmpty { "Unknown" }) }

        // Films section
        if (detail.films.isNotEmpty()) {
            item {
                Text("Films", style = MaterialTheme.typography.titleMedium)
            }
            items(detail.films) { film ->
                FilmCard(film = film)
            }
        }
    }
}
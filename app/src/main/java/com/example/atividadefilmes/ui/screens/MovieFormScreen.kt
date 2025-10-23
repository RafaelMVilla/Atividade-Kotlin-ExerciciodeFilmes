package com.example.atividadefilmes.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.atividadefilmes.data.model.Movie
import com.example.atividadefilmes.ui.viewmodel.MovieViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieFormScreen(
    movieId: Int?,            // null => criar; valor => editar
    onDone: () -> Unit,
    vm: MovieViewModel,
) {
    val editing = remember(movieId) { movieId != null }
    val existing = remember(movieId) { movieId?.let { vm.get(it) } }

    var title by remember { mutableStateOf(TextFieldValue(existing?.title ?: "")) }
    var year by remember { mutableStateOf(TextFieldValue(existing?.year ?: "")) }
    var rating by remember { mutableStateOf(TextFieldValue(existing?.rating?.toString() ?: "")) }
    var poster by remember { mutableStateOf(TextFieldValue(existing?.posterUrl ?: "")) }
    var overview by remember { mutableStateOf(TextFieldValue(existing?.overview ?: "")) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (editing) "Editar Filme" else "Novo Filme") },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {

            OutlinedTextField(
                value = title, onValueChange = { title = it },
                label = { Text("Título") }, modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = year, onValueChange = { year = it },
                label = { Text("Ano (ex.: 2014)") }, modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = rating, onValueChange = { rating = it },
                label = { Text("Nota (ex.: 8.5)") }, modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = poster,
                onValueChange = { poster = it },
                label = { Text("Poster URL (opcional)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 120.dp),
                maxLines = 2,
                singleLine = false
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = overview, onValueChange = { overview = it },
                label = { Text("Descrição") }, modifier = Modifier.fillMaxWidth(), minLines = 3
            )

            Spacer(Modifier.height(16.dp))

            val canSave = title.text.isNotBlank() &&
                    year.text.isNotBlank() &&
                    rating.text.toDoubleOrNull() != null

            Button(
                onClick = {
                    val r = rating.text.toDoubleOrNull() ?: 0.0
                    if (editing && existing != null) {
                        vm.edit(
                            existing.copy(
                                title = title.text.trim(),
                                year = year.text.trim(),
                                rating = r,
                                posterUrl = poster.text.trim(),
                                overview = overview.text.trim()
                            )
                        )
                    } else {
                        vm.add(
                            Movie(
                                id = 0, // será atribuído pelo repositório
                                title = title.text.trim(),
                                year = year.text.trim(),
                                rating = r,
                                posterUrl = poster.text.trim(),
                                overview = overview.text.trim()
                            )
                        )
                    }
                    onDone()
                },
                enabled = canSave,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (editing) "Salvar alterações" else "Adicionar filme")
            }
        }
    }
}

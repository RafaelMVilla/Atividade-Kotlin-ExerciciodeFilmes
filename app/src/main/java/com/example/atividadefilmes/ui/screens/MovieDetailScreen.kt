package com.example.atividadefilmes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.atividadefilmes.data.model.Movie
import com.example.atividadefilmes.data.repository.MovieRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(id: Int, onBack: () -> Unit) {
    val repo = remember { MovieRepository() }
    var movie by remember { mutableStateOf<Movie?>(null) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(id) {
        loading = true
        movie = repo.getById(id)
        loading = false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(movie?.title ?: "Detalhes") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Voltar") } }
            )
        }
    ) { padding ->
        if (loading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            movie?.let { m ->
                Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                    Image(
                        painter = rememberAsyncImagePainter(m.posterUrl),
                        contentDescription = m.title,
                        modifier = Modifier.fillMaxWidth().height(300.dp),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(m.title, style = MaterialTheme.typography.headlineSmall)
                    Text("Ano: ${m.year}  •  Nota: ${"%.1f".format(m.rating)}")
                    Spacer(Modifier.height(8.dp))
                    Text(m.overview, textAlign = TextAlign.Justify)
                }
            } ?: Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Filme não encontrado")
            }
        }
    }
}

package pt.monstrinho.bibliotecadamecristina.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pt.monstrinho.bibliotecadamecristina.data.entities.AppUser
import pt.monstrinho.bibliotecadamecristina.data.entities.Book

@Composable
fun LibraryScreen(
    bookList: List<Book>,
    currentUser: AppUser,
    onLogout: () -> Unit
) {
    Scaffold { paddingValues ->
        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Terminar sessão")
        };
        Spacer(modifier = Modifier);
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            items(bookList) { book ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = book.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(text = "Autor: ${book.author}")
                        Text(text = "Categoria: ${book.category}")
                    }
                }
            }
        }
    }
}
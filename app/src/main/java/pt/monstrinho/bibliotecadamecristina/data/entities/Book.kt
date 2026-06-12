package pt.monstrinho.bibliotecadamecristina.data.entities

data class Book(
    val title: String,
    val author: String,
    val category: String,
    val borrowed: Boolean = false
)
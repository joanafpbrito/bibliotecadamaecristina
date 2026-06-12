package pt.monstrinho.bibliotecadamecristina.screens

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import pt.monstrinho.bibliotecadamecristina.data.entities.AppUser

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UserScreen(currentUser: AppUser, onLogout: () -> Unit) {
    Scaffold() {}

}


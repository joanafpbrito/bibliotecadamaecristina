package pt.monstrinho.bibliotecadamecristina

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import pt.monstrinho.bibliotecadamecristina.data.entities.Book
import pt.monstrinho.bibliotecadamecristina.data.entities.UserRoleEnum
import pt.monstrinho.bibliotecadamecristina.data.entities.AppUser
import pt.monstrinho.bibliotecadamecristina.screens.AdminScreen
import pt.monstrinho.bibliotecadamecristina.screens.LoginScreen
import pt.monstrinho.bibliotecadamecristina.screens.UserScreen
import pt.monstrinho.bibliotecadamecristina.ui.theme.BibliotecaDaMãeCristinaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
/*
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "biblioteca_database"
        ).build()

*/
        val bookList = listOf(
            Book("1984", "George Orwell", "Ficção"),
            Book("Dom Quixote", "Cervantes", "Clássico"),
            Book("Harry Potter", "J.K Rowling", "Fantasia")
        )

        setContent {
            BibliotecaDaMãeCristinaTheme {
                var users by remember {
                    mutableStateOf(
                        listOf(
                            AppUser(1, "maeCristina", "1996", UserRoleEnum.ADMIN)
                        )
                    )
                }

                var currentUser by remember {
                    mutableStateOf<AppUser?>(null)
                }

                if (currentUser == null) {
                    LoginScreen(
                        users = users,
                        onLoginSuccess = { user ->
                            currentUser = user
                        },
                        onRegister = { newUser ->
                            users = users + newUser
                        }
                    )
                } else {
                    when (currentUser!!.role) {
                        UserRoleEnum.ADMIN -> {
                            AdminScreen(
                                currentUser = currentUser!!,
                                onLogout = {
                                    currentUser = null
                                }
                            )
                        }

                        UserRoleEnum.USER -> {
                            UserScreen(
                                currentUser = currentUser!!,
                                onLogout = {
                                    currentUser = null
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}



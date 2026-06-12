package pt.monstrinho.bibliotecadamecristina.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import pt.monstrinho.bibliotecadamecristina.data.entities.AppUser
import pt.monstrinho.bibliotecadamecristina.data.entities.UserRoleEnum

@Composable
fun LoginScreen(
    users: List<AppUser>,
    onLoginSuccess: (AppUser) -> Unit,
    onRegister: (AppUser) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Biblioteca da Mãe Cristina",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Utilizador") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Palavra-passe") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))


        Button(
            onClick = {
                val foundUser = users.find {
                    it.username == username && it.password == password
                }

                if (foundUser != null) {
                    onLoginSuccess(foundUser)
                } else {
                    errorMessage = "Utilizador ou palavra-passe inválidos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }

        OutlinedButton(
            onClick = {
                when {
                    username.isBlank() || password.isBlank() -> {
                        errorMessage = "Preenche o utilizador e a palavra-passe"
                    }

                    users.any { it.username == username } -> {
                        errorMessage = "Esse utilizador já existe"
                    }

                    else -> {
                        val newUser = AppUser(
                            username = username,
                            password = password,
                            role = UserRoleEnum.USER
                        )

                        onRegister(newUser)
                        onLoginSuccess(newUser)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Criar conta")
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

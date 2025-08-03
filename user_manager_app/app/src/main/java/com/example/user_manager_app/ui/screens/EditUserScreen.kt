package com.example.user_manager_app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.user_manager_app.data.local.User
import com.example.user_manager_app.viewmodel.UserViewModel

@Composable
fun EditUserScreen(
    viewModel: UserViewModel,
    navController: NavController,
    userId: Int
) {
    var user by remember { mutableStateOf<User?>(null) }

    // Load user data once when composable enters
    LaunchedEffect(key1 = userId) {
        user = viewModel.getUserById(userId)
    }

    user?.let { currentUser ->
        var firstname by remember { mutableStateOf(currentUser.firstname) }
        var lastname by remember { mutableStateOf(currentUser.lastname) }
        var email by remember { mutableStateOf(currentUser.email) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Edit User", style = MaterialTheme.typography.headlineSmall)

            OutlinedTextField(
                value = firstname,
                onValueChange = { firstname = it },
                label = { Text("First Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = lastname,
                onValueChange = { lastname = it },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val updatedUser = currentUser.copy(
                        firstname = firstname,
                        lastname = lastname,
                        email = email
                    )
                    viewModel.update(updatedUser)
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Update User")
            }
        }
    } ?: run {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}

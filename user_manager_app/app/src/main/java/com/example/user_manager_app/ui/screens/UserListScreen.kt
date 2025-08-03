package com.example.user_manager_app.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.user_manager_app.data.local.User
import com.example.user_manager_app.viewmodel.UserViewModel
@Composable
fun UserListScreen(viewModel: UserViewModel, navController: NavController) {
    val users by viewModel.allUsers.observeAsState(emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("add_user") }) {
                Icon(Icons.Default.Add, contentDescription = "Add User")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(users) { user ->
                UserItem(
                    user = user,
                    onDelete = { viewModel.delete(user) },
                    onUpdate = {

                        navController.navigate("edit_user/${user.id}")
                    }
                )
            }
        }
    }
}

@Composable
fun UserItem(
    user: User,
    onDelete: () -> Unit,
    onUpdate: (User) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${user.firstname} ${user.lastname}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = user.email, style = MaterialTheme.typography.bodyMedium)
            }
            Row {
                Button(
                    onClick = { onUpdate(user) },
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("Update")
                }
                Button(onClick = onDelete) {
                    Text("Delete")
                }
            }
        }
    }
}

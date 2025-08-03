package com.example.user_manager_app.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.user_manager_app.data.local.User
@Composable
fun AddUserScreen(viewModel: com.example.user_manager_app.viewmodel.UserViewModel, navController: NavController) {
    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(value = firstname, onValueChange = { firstname = it }, label = { Text("First Name") })
        OutlinedTextField(value = lastname, onValueChange = { lastname = it }, label = { Text("Last Name") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })

        Button(
            onClick = {
                viewModel.insert(User(firstname = firstname, lastname = lastname, email = email))
                navController.navigate("user_list")
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Save User")
        }
    }
}

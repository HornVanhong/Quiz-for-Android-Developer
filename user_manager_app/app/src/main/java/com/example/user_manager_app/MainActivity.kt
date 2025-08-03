package com.example.user_manager_app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.user_manager_app.data.local.AppDatabase
import com.example.user_manager_app.data.repository.UserRepository
import com.example.user_manager_app.viewmodel.UserViewModel
import com.example.user_manager_app.ui.navigation.AppNavGraph
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "users.db"
        ).build()

        val repository = UserRepository(db.userDao())
        val viewModel = UserViewModel(repository)

        setContent {
            AppNavGraph(viewModel)
        }
    }
}

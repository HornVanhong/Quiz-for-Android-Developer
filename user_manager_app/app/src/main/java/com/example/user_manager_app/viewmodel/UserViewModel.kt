package com.example.user_manager_app.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.asLiveData
import com.example.user_manager_app.data.local.User
import com.example.user_manager_app.data.repository.UserRepository
import kotlinx.coroutines.launch
class UserViewModel(private val repository: UserRepository) : ViewModel() {

    val allUsers = repository.allUsers.asLiveData()

    fun insert(user: User) = viewModelScope.launch {
        repository.insert(user)
    }

    fun update(user: User) = viewModelScope.launch {
        repository.update(user)
    }

    fun delete(user: User) = viewModelScope.launch {
        repository.delete(user)
    }


    suspend fun getUserById(id: Int): User? {
        return repository.getUserById(id)
    }
}

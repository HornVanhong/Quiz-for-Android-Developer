package com.example.user_manager_app.data.repository
import com.example.user_manager_app.data.local.User
import com.example.user_manager_app.data.local.UserDao
import kotlinx.coroutines.flow.Flow
class UserRepository(private val dao: UserDao) {

    val allUsers: Flow<List<User>> = dao.getAllUsers()

    suspend fun insert(user: User) = dao.insert(user)

    suspend fun update(user: User) = dao.update(user)

    suspend fun delete(user: User) = dao.delete(user)

    suspend fun getUserById(id: Int): User? = dao.getUserById(id)
}

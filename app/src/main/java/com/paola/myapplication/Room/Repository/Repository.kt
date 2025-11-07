package com.paola.myapplication.Room.Repository

import com.paola.myapplication.Room.DAO.UserDao
import com.paola.myapplication.Room.Entity.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class Repository @Inject constructor(private val userDatabaseDao: UserDao) {
    fun getAllUsers(): Flow<List<User>> = userDatabaseDao.getAll()
        .flowOn(Dispatchers.IO)
        .conflate()

    suspend fun insert(user: User) = userDatabaseDao.insert(user)




}


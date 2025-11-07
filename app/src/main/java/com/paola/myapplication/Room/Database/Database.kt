package com.paola.myapplication.Room.Database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.paola.myapplication.Room.DAO.UserDao
import com.paola.myapplication.Room.Entity.User

@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class Database: RoomDatabase() {
    abstract fun userDao(): UserDao
}

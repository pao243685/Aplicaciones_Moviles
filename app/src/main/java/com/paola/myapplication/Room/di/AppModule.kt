package com.paola.myapplication.Room.di

import android.content.Context
import androidx.room.Room
import com.paola.myapplication.Room.DAO.UserDao
import com.paola.myapplication.Room.Database.Database
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun providesUserDao(userDatabase: Database): UserDao {
        return userDatabase.userDao()
    }

    @Singleton
    @Provides
    fun providesUserDatabase(@ApplicationContext context: Context) : Database {
        return Room.databaseBuilder(
            context,
            Database::class.java,
            "user_db"
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }

}



/*


    @Singleton
    @Provides
    fun providesCronosDatabase(@ApplicationContext context: Context) : CronosDatabase {
        return Room.databaseBuilder(
            context,
            CronosDatabase::class.java,
            "cronos_db"
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }

}*/
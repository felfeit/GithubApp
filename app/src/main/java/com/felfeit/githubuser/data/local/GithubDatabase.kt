package com.felfeit.githubuser.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.felfeit.githubuser.data.local.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1, exportSchema = false)
abstract class GithubDatabase: RoomDatabase() {
    abstract fun dao(): GithubDao
}
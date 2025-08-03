package com.felfeit.githubuser.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.felfeit.githubuser.data.local.entity.UserEntity

@Dao
interface GithubDao {
    @Query("SELECT * FROM users ORDER BY login ASC")
    fun getFavoriteUsers(): LiveData<List<UserEntity>>

    @Query("SELECT * FROM users WHERE login = :login LIMIT 1")
    fun getFavoriteUserByUsername(login: String): LiveData<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Delete
    suspend fun deleteUser(user: UserEntity)
}
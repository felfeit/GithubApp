package com.felfeit.githubuser.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    @ColumnInfo("id")
    val id: Int,
    @ColumnInfo("login")
    val login: String,
    @ColumnInfo("avatar_url")
    val avatarUrl: String,
    @ColumnInfo("is_favorite")
    val isFavorite: Boolean
)
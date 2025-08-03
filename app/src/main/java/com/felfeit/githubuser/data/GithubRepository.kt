package com.felfeit.githubuser.data

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import com.felfeit.githubuser.data.local.GithubDao
import com.felfeit.githubuser.data.local.entity.UserEntity
import com.felfeit.githubuser.data.remote.ApiService
import com.felfeit.githubuser.data.remote.response.UserDetailResponse
import com.felfeit.githubuser.data.remote.response.UserRepositoryResponseItem
import com.felfeit.githubuser.data.remote.response.UserResponseItem
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GithubRepository @Inject constructor(
    private val apiService: ApiService,
    private val dao: GithubDao,
) {

    fun getUsers(): LiveData<Result<List<UserResponseItem>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.getUsers()
            emit(Result.Success(response))
        } catch (e: Exception) {
            Log.d(TAG, "getUsers: ${e.message.toString()}")
            emit(Result.Error(e.message.toString()))
        }
    }

    fun searchUsers(query: String): LiveData<Result<List<UserResponseItem>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.searchUsers(query)
            val users = response.items ?: emptyList()
            emit(Result.Success(users))
        } catch (e: Exception) {
            Log.d(TAG, "searchUsers: ${e.message.toString()}")
            emit(Result.Error(e.message.toString()))
        }
    }

    fun getUserDetail(username: String): LiveData<Result<UserDetailResponse>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.getUserDetail(username)
            emit(Result.Success(response))
        } catch (e: Exception) {
            Log.d(TAG, "getUserDetail: ${e.message.toString()}")
            emit(Result.Error(e.message.toString()))
        }
    }

    fun getUserFollowers(username: String): LiveData<Result<List<UserResponseItem>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.getUserFollowers(username)
            emit(Result.Success(response))
        } catch (e: Exception) {
            Log.d(TAG, "getUserDetail: ${e.message.toString()}")
            emit(Result.Error(e.message.toString()))
        }
    }

    fun getUserFollowing(username: String): LiveData<Result<List<UserResponseItem>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.getUserFollowing(username)
            emit(Result.Success(response))
        } catch (e: Exception) {
            Log.d(TAG, "getUserDetail: ${e.message.toString()}")
            emit(Result.Error(e.message.toString()))
        }
    }

    fun getUserRepositories(username: String): LiveData<Result<List<UserRepositoryResponseItem>>> =
        liveData {
            emit(Result.Loading)
            try {
                val response = apiService.getUserRepositories(username)
                emit(Result.Success(response))
            } catch (e: Exception) {
                Log.d(TAG, "getUserRepositories: ${e.message.toString()}")
                emit(Result.Error(e.message.toString()))
            }
        }

    fun getFavoriteUsers(): LiveData<List<UserEntity>> {
        return dao.getFavoriteUsers()
    }

    fun getFavoriteUserByUsername(username: String): LiveData<UserEntity?> {
        return dao.getFavoriteUserByUsername(username)
    }

    suspend fun setFavoriteUser(user: UserEntity, isFavorite: Boolean) {
        if (isFavorite) {
            dao.insertUser(user)
        } else {
            dao.deleteUser(user)
        }
    }

    companion object {
        private const val TAG = "GithubRepository"
    }
}
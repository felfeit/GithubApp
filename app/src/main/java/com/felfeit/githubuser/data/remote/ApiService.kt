package com.felfeit.githubuser.data.remote

import com.felfeit.githubuser.data.remote.response.SearchUsersResponse
import com.felfeit.githubuser.data.remote.response.UserDetailResponse
import com.felfeit.githubuser.data.remote.response.UserRepositoryResponse
import com.felfeit.githubuser.data.remote.response.UserResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("/users")
    suspend fun getUsers(): UserResponse

    @GET("/users/{username}/followers")
    suspend fun getUserFollowers(
        @Path("username") username: String,
    ): UserResponse

    @GET("/users/{username}/following")
    suspend fun getUserFollowing(
        @Path("username") username: String,
    ): UserResponse

    @GET("/users/{username}")
    suspend fun getUserDetail(
        @Path("username") username: String,
    ): UserDetailResponse

    @GET("/search/users")
    suspend fun searchUsers(
        @Query("q") query: String,
    ): SearchUsersResponse

    @GET("/users/{username}/repos")
    suspend fun getUserRepositories(
        @Path("username") username: String,
    ): UserRepositoryResponse
}
package com.felfeit.githubuser.di

import android.content.Context
import androidx.room.Room
import com.felfeit.githubuser.BuildConfig
import com.felfeit.githubuser.data.local.GithubDao
import com.felfeit.githubuser.data.local.GithubDatabase
import com.felfeit.githubuser.data.remote.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    private const val BASE_URL = "https://api.github.com"

    @Provides
    fun provideLocalDatabase(
        @ApplicationContext context: Context,
    ): GithubDatabase {
        return Room.databaseBuilder(context, GithubDatabase::class.java, "favorite.db").build()
    }

    @Provides
    fun provideDao(database: GithubDatabase): GithubDao = database.dao()

    @Provides
    @Singleton
    fun provideRemoteDataSource(): ApiService {
        val interceptor = Interceptor { chain ->
            val requestHeaders = chain.request().newBuilder()
                .addHeader("Authorization", "token ${BuildConfig.API_TOKEN}")
                .build()
            chain.proceed(requestHeaders)
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor().setLevel(
                    if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
                    else HttpLoggingInterceptor.Level.BASIC
                )
            )
            .addInterceptor(interceptor)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        return retrofit.create(ApiService::class.java)
    }
}
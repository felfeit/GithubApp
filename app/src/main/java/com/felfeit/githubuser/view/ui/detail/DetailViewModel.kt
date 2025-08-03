package com.felfeit.githubuser.view.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.felfeit.githubuser.data.GithubRepository
import com.felfeit.githubuser.data.local.entity.UserEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: GithubRepository,
) : ViewModel() {
    fun getUserDetail(username: String) = repository.getUserDetail(username)

    fun getUserRepositories(username: String) = repository.getUserRepositories(username)

    fun toggleUserFavorite(user: UserEntity, isFavorite: Boolean) {
        viewModelScope.launch {
            repository.setFavoriteUser(user, isFavorite)
        }
    }

    fun isFavoriteUser(username: String) = repository.getFavoriteUserByUsername(username)
}
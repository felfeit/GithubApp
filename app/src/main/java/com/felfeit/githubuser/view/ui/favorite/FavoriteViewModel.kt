package com.felfeit.githubuser.view.ui.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.felfeit.githubuser.data.GithubRepository
import com.felfeit.githubuser.data.local.entity.UserEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val repository: GithubRepository,
) : ViewModel() {
    val favoriteUsers = repository.getFavoriteUsers()

    fun removeFavoriteUser(user: UserEntity) {
        viewModelScope.launch {
            repository.setFavoriteUser(user, false)
        }
    }
}
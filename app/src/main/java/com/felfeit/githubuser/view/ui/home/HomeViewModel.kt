package com.felfeit.githubuser.view.ui.home

import androidx.lifecycle.ViewModel
import com.felfeit.githubuser.data.GithubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: GithubRepository,
) : ViewModel() {
    val users = repository.getUsers()
}
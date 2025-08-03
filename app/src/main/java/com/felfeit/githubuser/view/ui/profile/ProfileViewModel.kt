package com.felfeit.githubuser.view.ui.profile

import androidx.lifecycle.ViewModel
import com.felfeit.githubuser.data.GithubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    repository: GithubRepository,
) : ViewModel() {
    val user = repository.getUserDetail("felfeit")
    val repositories = repository.getUserRepositories("felfeit")
}
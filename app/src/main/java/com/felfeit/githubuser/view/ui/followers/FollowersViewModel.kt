package com.felfeit.githubuser.view.ui.followers

import androidx.lifecycle.ViewModel
import com.felfeit.githubuser.data.GithubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FollowersViewModel @Inject constructor(
    private val repository: GithubRepository,
) : ViewModel() {
    fun getUserFollowers(username: String) = repository.getUserFollowers(username)
}
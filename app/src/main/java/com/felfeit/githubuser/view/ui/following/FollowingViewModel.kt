package com.felfeit.githubuser.view.ui.following

import androidx.lifecycle.ViewModel
import com.felfeit.githubuser.data.GithubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FollowingViewModel @Inject constructor(
    private val repository: GithubRepository,
) : ViewModel() {
    fun getUserFollowing(username: String) = repository.getUserFollowing(username)
}
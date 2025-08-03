package com.felfeit.githubuser.view.ui.search

import androidx.lifecycle.ViewModel
import com.felfeit.githubuser.data.GithubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: GithubRepository,
) : ViewModel() {
    fun searchUsers(query: String) = repository.searchUsers(query)
}
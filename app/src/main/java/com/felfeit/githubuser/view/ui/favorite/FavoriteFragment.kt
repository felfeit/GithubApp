package com.felfeit.githubuser.view.ui.favorite

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.felfeit.githubuser.R
import com.felfeit.githubuser.databinding.FragmentFavoriteBinding
import com.felfeit.githubuser.view.adapter.FavoriteUserAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class FavoriteFragment : Fragment(R.layout.fragment_favorite) {
    private val binding by viewBinding(FragmentFavoriteBinding::bind)
    private val viewModel: FavoriteViewModel by viewModels()
    private val adapter = FavoriteUserAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeFavoriteUsers()
    }

    private fun setupRecyclerView() {
        binding.rvFavorites.apply {
            adapter = this@FavoriteFragment.adapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        adapter.setOnItemClickCallback { user ->
            val action = FavoriteFragmentDirections.actionFavoriteToUserDetail(user.login)
            findNavController().navigate(action)
        }
        adapter.setOnDeleteClickCallback { user ->
            viewModel.removeFavoriteUser(user)
        }
    }

    private fun observeFavoriteUsers() {
        viewModel.favoriteUsers.observe(viewLifecycleOwner) { users ->
            if (users.isNullOrEmpty()) {
                showMessage(getString(R.string.no_favorite_users))
                showList(false)
            } else {
                showList(true)
                adapter.submitList(users)
            }
        }
    }

    private fun showMessage(message: String) {
        binding.tvMessage.text = message
        binding.tvMessage.visibility = View.VISIBLE
    }

    private fun showList(isVisible: Boolean) {
        binding.rvFavorites.visibility = if (isVisible) View.VISIBLE else View.GONE
        binding.tvMessage.visibility = if (isVisible) View.GONE else View.VISIBLE
    }
}
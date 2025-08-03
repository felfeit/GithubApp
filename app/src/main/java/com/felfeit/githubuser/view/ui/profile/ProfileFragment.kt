package com.felfeit.githubuser.view.ui.profile

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.felfeit.githubuser.R
import com.felfeit.githubuser.data.Result
import com.felfeit.githubuser.data.remote.response.UserDetailResponse
import com.felfeit.githubuser.databinding.FragmentProfileBinding
import com.felfeit.githubuser.utils.LoadingDialog
import com.felfeit.githubuser.view.adapter.RepositoryAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class ProfileFragment : Fragment(R.layout.fragment_profile) {
    private val binding by viewBinding(FragmentProfileBinding::bind)
    private val viewModel: ProfileViewModel by viewModels()
    private val adapter = RepositoryAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeProfile()
        binding.userDetailLayout.containerFollowers.setOnClickListener {
            val action = ProfileFragmentDirections.actionProfileToFollower("felfeit")
            findNavController().navigate(action)
        }
        binding.userDetailLayout.containerFollowing.setOnClickListener {
            val action = ProfileFragmentDirections.actionProfileToFollowing("felfeit")
            findNavController().navigate(action)
        }
    }

    private fun bindData(user: UserDetailResponse) {
        with(binding.userDetailLayout) {
            Glide.with(requireContext())
                .load(user.avatarUrl)
                .into(ivUserAvatar)
            tvName.text = user.name
            tvFollowers.text = user.followers.toString()
            tvFollowing.text = user.following.toString()
            tvBio.text = if (user.bio.isNullOrEmpty()) {
                "No bio"
            } else {
                user.bio
            }

            buttonFavorite.visibility = View.GONE
        }
    }

    private fun setupRecyclerView() {
        binding.userDetailLayout.apply {
            rvRepositories.adapter = adapter
            rvRepositories.layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun observeProfile() {
        viewModel.user.observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Error -> {
                    showError(true)
                    showLoading(false)
                }
                is Result.Loading -> {
                    showError(false)
                    showLoading(true)
                }
                is Result.Success -> {
                    showLoading(false)
                    showError(false)
                    bindData(result.data)
                }
            }
        }

        viewModel.repositories.observe(viewLifecycleOwner) { result ->
            if (result is Result.Success) {
                adapter.submitList(result.data)
                binding.userDetailLayout.tvRepository.text = result.data.size.toString()
            }
        }

    }

    private fun showLoading(isLoading: Boolean) {
        if (isLoading) LoadingDialog.show(requireContext()) else LoadingDialog.hide()
        binding.contentScrollView.visibility = if (isLoading) View.GONE else View.VISIBLE
    }

    private fun showError(isError: Boolean) {
        if (isError) {
            try {
                binding.errorViewStub.inflate()
            } catch (e: Exception) {
                binding.errorViewStub.visibility = View.VISIBLE
            }
        } else {
            binding.errorViewStub.visibility = View.GONE
        }
    }
}
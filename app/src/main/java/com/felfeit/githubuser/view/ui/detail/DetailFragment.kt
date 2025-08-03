package com.felfeit.githubuser.view.ui.detail

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.felfeit.githubuser.R
import com.felfeit.githubuser.data.Result
import com.felfeit.githubuser.data.local.entity.UserEntity
import com.felfeit.githubuser.data.remote.response.UserDetailResponse
import com.felfeit.githubuser.databinding.FragmentDetailBinding
import com.felfeit.githubuser.utils.LoadingDialog
import com.felfeit.githubuser.view.adapter.RepositoryAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class DetailFragment : Fragment(R.layout.fragment_detail) {
    private val binding by viewBinding(FragmentDetailBinding::bind)
    private val viewModel: DetailViewModel by viewModels()
    private val adapter = RepositoryAdapter()
    private var isFavorite: Boolean = false
    private var currentUser: UserDetailResponse? = null
    private var favoriteUser: UserEntity? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val args = DetailFragmentArgs.fromBundle(requireArguments())
        val username = args.username
        (activity as AppCompatActivity).supportActionBar?.title = username

        setupRecyclerView()
        observeData(username)
        setupFavoriteButtonListener()

        binding.userDetailLayout.containerFollowers.setOnClickListener {
            val action = DetailFragmentDirections.actionUserDetailToFollower(username)
            findNavController().navigate(action)
        }
        binding.userDetailLayout.containerFollowing.setOnClickListener {
            val action = DetailFragmentDirections.actionUserDetailToFollowing(username)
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
                getString(R.string.no_bio_text)
            } else {
                user.bio
            }
        }
    }

    private fun setupRecyclerView() {
        binding.userDetailLayout.apply {
            rvRepositories.adapter = adapter
            rvRepositories.layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun observeData(username: String) {
        viewModel.getUserDetail(username).observe(viewLifecycleOwner) { result ->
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
                    currentUser = result.data
                    bindData(result.data)
                }
            }
        }

        viewModel.getUserRepositories(username).observe(viewLifecycleOwner) { result ->
            if (result is Result.Success) {
                adapter.submitList(result.data)
                binding.userDetailLayout.tvRepository.text = result.data.size.toString()
            }
        }

        viewModel.isFavoriteUser(username).observe(viewLifecycleOwner) { userEntity ->
            isFavorite = userEntity != null
            favoriteUser = userEntity
            updateFavoriteButton()
        }
    }

    private fun setupFavoriteButtonListener() {
        binding.userDetailLayout.buttonFavorite.setOnClickListener {
            currentUser?.let { userDetail ->
                val userToSave = favoriteUser ?: UserEntity(
                    id = userDetail.id ?: -1,
                    login = userDetail.login ?: "",
                    avatarUrl = userDetail.avatarUrl ?: "",
                    isFavorite = true
                )
                viewModel.toggleUserFavorite(userToSave, !isFavorite)
            }
        }
    }

    private fun updateFavoriteButton() {
        val button = binding.userDetailLayout.buttonFavorite
        if (isFavorite) {
            button.text = getString(R.string.unfavorite_button_text)
            button.icon = ContextCompat.getDrawable(requireContext(), R.drawable.favorite_24px)
        } else {
            button.text = getString(R.string.favorite_button_text)
            button.icon =
                ContextCompat.getDrawable(requireContext(), R.drawable.favorite_outline_24px)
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
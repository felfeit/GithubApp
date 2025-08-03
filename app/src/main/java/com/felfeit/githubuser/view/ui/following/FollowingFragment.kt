package com.felfeit.githubuser.view.ui.following

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.felfeit.githubuser.R
import com.felfeit.githubuser.data.Result
import com.felfeit.githubuser.databinding.FragmentFollowingBinding
import com.felfeit.githubuser.utils.LoadingDialog
import com.felfeit.githubuser.view.adapter.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding


@AndroidEntryPoint
class FollowingFragment : Fragment(R.layout.fragment_following) {
    private val binding by viewBinding(FragmentFollowingBinding::bind)
    private val viewModel: FollowingViewModel by viewModels()
    private val adapter = UserAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val args = FollowingFragmentArgs.fromBundle(requireArguments())
        val username = args.username
        (activity as AppCompatActivity).supportActionBar?.title = "$username\'s following"
        setupRecyclerView()
        observeFollowers(username)
    }

    private fun setupRecyclerView() {
        binding.rvFollowing.adapter = adapter
        binding.rvFollowing.layoutManager = LinearLayoutManager(context)
        adapter.setOnItemClickCallback { user ->
            val action = FollowingFragmentDirections.actionFollowingToUserDetail(user.login)
            findNavController().navigate(directions = action)
        }
    }

    private fun observeFollowers(username: String) {
        viewModel.getUserFollowing(username).observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Error -> {
                    LoadingDialog.hide()
                    binding.errorLayout.root.visibility = View.VISIBLE
                    binding.rvFollowing.visibility = View.GONE
                }
                is Result.Loading -> {
                    LoadingDialog.show(requireContext())
                    binding.rvFollowing.visibility = View.GONE
                    binding.errorLayout.root.visibility = View.GONE
                }
                is Result.Success -> {
                    LoadingDialog.hide()
                    adapter.submitList(result.data)
                    binding.rvFollowing.visibility = View.VISIBLE
                    binding.errorLayout.root.visibility = View.GONE
                }
            }
        }
    }
}
package com.felfeit.githubuser.view.ui.followers

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.felfeit.githubuser.R
import com.felfeit.githubuser.data.Result
import com.felfeit.githubuser.databinding.FragmentFollowersBinding
import com.felfeit.githubuser.utils.LoadingDialog
import com.felfeit.githubuser.view.adapter.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class FollowersFragment : Fragment(R.layout.fragment_followers) {
    private val binding by viewBinding(FragmentFollowersBinding::bind)
    private val viewModel: FollowersViewModel by viewModels()
    private val adapter = UserAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val args = FollowersFragmentArgs.fromBundle(requireArguments())
        val username = args.username
        (activity as AppCompatActivity).supportActionBar?.title = "$username\'s followers"
        setupRecyclerView()
        observeFollowers(username)
    }

    private fun setupRecyclerView() {
        binding.rvFollowers.adapter = adapter
        binding.rvFollowers.layoutManager = LinearLayoutManager(context)
        adapter.setOnItemClickCallback { user ->
            val action = FollowersFragmentDirections.actionFollowerToUserDetail(user.login)
            findNavController().navigate(directions = action)
        }
    }

    private fun observeFollowers(username: String) {
        viewModel.getUserFollowers(username).observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Error -> {
                    LoadingDialog.hide()
                    binding.errorLayout.root.visibility = View.VISIBLE
                    binding.rvFollowers.visibility = View.GONE
                }
                is Result.Loading -> {
                    LoadingDialog.show(requireContext())
                    binding.rvFollowers.visibility = View.GONE
                    binding.errorLayout.root.visibility = View.GONE
                }
                is Result.Success -> {
                    LoadingDialog.hide()
                    adapter.submitList(result.data)
                    binding.rvFollowers.visibility = View.VISIBLE
                    binding.errorLayout.root.visibility = View.GONE
                }
            }
        }
    }
}
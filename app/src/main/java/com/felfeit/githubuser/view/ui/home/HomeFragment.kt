package com.felfeit.githubuser.view.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.felfeit.githubuser.R
import com.felfeit.githubuser.data.Result
import com.felfeit.githubuser.databinding.FragmentHomeBinding
import com.felfeit.githubuser.utils.LoadingDialog
import com.felfeit.githubuser.view.adapter.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class HomeFragment : Fragment(R.layout.fragment_home) {
    private val binding by viewBinding(FragmentHomeBinding::bind)
    private val viewModel: HomeViewModel by viewModels()
    private val adapter = UserAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeUsers()
    }

    private fun setupRecyclerView() {
        binding.rvUsers.adapter = adapter
        binding.rvUsers.layoutManager = LinearLayoutManager(context)
        adapter.setOnItemClickCallback { user ->
            val action = HomeFragmentDirections.actionHomeToUserDetail(user.login)
            findNavController().navigate(directions = action)
        }
    }

    private fun observeUsers() {
        viewModel.users.observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Error -> {
                    LoadingDialog.hide()
                    binding.errorLayout.root.visibility = View.VISIBLE
                    binding.rvUsers.visibility = View.GONE
                }

                is Result.Loading -> {
                    LoadingDialog.show(requireContext())
                    binding.rvUsers.visibility = View.GONE
                    binding.errorLayout.root.visibility = View.GONE
                }

                is Result.Success -> {
                    LoadingDialog.hide()
                    adapter.submitList(result.data)
                    binding.rvUsers.visibility = View.VISIBLE
                    binding.errorLayout.root.visibility = View.GONE
                }
            }
        }
    }
}
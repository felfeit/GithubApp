package com.felfeit.githubuser.view.ui.search

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.felfeit.githubuser.R
import com.felfeit.githubuser.data.Result
import com.felfeit.githubuser.databinding.FragmentSearchBinding
import com.felfeit.githubuser.utils.LoadingDialog
import com.felfeit.githubuser.view.adapter.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class SearchFragment : Fragment(R.layout.fragment_search) {
    private val binding by viewBinding(FragmentSearchBinding::bind)
    private val viewModel: SearchViewModel by viewModels()
    private val adapter = UserAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearchInput()
        showMessage(getString(R.string.search_initial_message), true)
    }

    private fun setupRecyclerView() {
        binding.rvSearch.apply {
            adapter = this@SearchFragment.adapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        adapter.setOnItemClickCallback { user ->
            val action = SearchFragmentDirections.actionSearchToUserDetail(user.login)
            findNavController().navigate(action)
        }
    }

    private fun setupSearchInput() {
        binding.searchEditText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = binding.searchEditText.text.toString().trim()
                if (query.isNotEmpty()) {
                    observeData(query)
                    hideKeyboard()
                } else {
                    showMessage(getString(R.string.search_initial_message), true)
                    showResults(false)
                }
                true
            } else {
                false
            }
        }
    }

    private fun observeData(query: String) {
        viewModel.searchUsers(query).observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Error -> {
                    LoadingDialog.hide()
                    showError(true)
                    showMessage(null, false)
                    showResults(false)
                }
                is Result.Loading -> {
                    LoadingDialog.show(requireContext())
                    showError(false)
                    showMessage(null, false)
                    showResults(false)
                }
                is Result.Success -> {
                    LoadingDialog.hide()
                    showError(false)
                    if (result.data.isEmpty()) {
                        showMessage(getString(R.string.search_no_results), true)
                        showResults(false)
                    } else {
                        showMessage(null, false)
                        showResults(true)
                        adapter.submitList(result.data)
                    }
                }
            }
        }
    }

    private fun showError(isError: Boolean) {
        binding.errorLayout.root.visibility = if (isError) View.VISIBLE else View.GONE
    }

    private fun showMessage(message: String?, isVisible: Boolean) {
        binding.tvMessage.visibility = if (isVisible) View.VISIBLE else View.GONE
        if (message != null) {
            binding.tvMessage.text = message
        }
    }

    private fun showResults(isVisible: Boolean) {
        binding.rvSearch.visibility = if (isVisible) View.VISIBLE else View.GONE
    }

    private fun hideKeyboard() {
        val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.searchEditText.windowToken, 0)
    }
}
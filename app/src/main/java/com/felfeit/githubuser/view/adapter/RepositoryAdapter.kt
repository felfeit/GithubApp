package com.felfeit.githubuser.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.felfeit.githubuser.data.remote.response.UserRepositoryResponseItem
import com.felfeit.githubuser.databinding.ItemRepositoryBinding

class RepositoryAdapter :
    ListAdapter<UserRepositoryResponseItem, RepositoryAdapter.RepositoryViewHolder>(DIFF_CALLBACK) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): RepositoryViewHolder {
        val binding =
            ItemRepositoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RepositoryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: RepositoryViewHolder,
        position: Int,
    ) {
        val data = getItem(position)
        holder.bind(data)
    }

    inner class RepositoryViewHolder(private val binding: ItemRepositoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(repository: UserRepositoryResponseItem) {
            binding.apply {
                tvRepositoryName.text = repository.name
                tvRepositoryDescription.text = if(repository.description.isNullOrEmpty()) {
                    "No description"
                } else {
                    repository.description
                }
                tvLanguage.text = if (repository.language.isNullOrEmpty()) {
                    "No language specified"
                } else {
                    repository.language
                }
                tvForksCount.text = repository.forksCount.toString()
                tvStarsCount.text = repository.stargazersCount.toString()
            }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<UserRepositoryResponseItem>() {
            override fun areItemsTheSame(
                oldItem: UserRepositoryResponseItem,
                newItem: UserRepositoryResponseItem,
            ): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: UserRepositoryResponseItem,
                newItem: UserRepositoryResponseItem,
            ): Boolean = oldItem == newItem
        }
    }
}
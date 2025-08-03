package com.felfeit.githubuser.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.felfeit.githubuser.data.remote.response.UserResponseItem
import com.felfeit.githubuser.databinding.ItemUserBinding

class UserAdapter :
    ListAdapter<UserResponseItem, UserAdapter.UserViewHolder>(DIFF_CALLBACK) {

    private var onItemClickCallback: ((UserResponseItem) -> Unit)? = null

    fun setOnItemClickCallback(callback: (UserResponseItem) -> Unit) {
        this.onItemClickCallback = callback
    }

    inner class UserViewHolder(private val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(user: UserResponseItem) {
            binding.apply {
                Glide.with(ivUserAvatar.context)
                    .load(user.avatarUrl)
                    .into(ivUserAvatar)
                tvUsername.text = user.login

                buttonDelete.visibility = View.GONE
                root.setOnClickListener {
                    onItemClickCallback?.invoke(user)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = getItem(position)
        holder.bind(user)
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<UserResponseItem>() {
            override fun areItemsTheSame(
                oldItem: UserResponseItem,
                newItem: UserResponseItem,
            ): Boolean = oldItem.id == newItem.id


            override fun areContentsTheSame(
                oldItem: UserResponseItem,
                newItem: UserResponseItem,
            ): Boolean = oldItem == newItem

        }
    }
}
package com.felfeit.githubuser.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.felfeit.githubuser.data.local.entity.UserEntity
import com.felfeit.githubuser.databinding.ItemUserBinding

class FavoriteUserAdapter:
    ListAdapter<UserEntity, FavoriteUserAdapter.FavoriteUserViewHolder>(DIFF_CALLBACK) {

    private var onItemClickCallback: ((UserEntity) -> Unit)? = null
    private var onDeleteClickCallback: ((UserEntity) -> Unit)?? = null

    fun setOnItemClickCallback(callback: ((UserEntity) -> Unit)?) {
        this.onItemClickCallback = callback
    }

    fun setOnDeleteClickCallback(callback: ((UserEntity) -> Unit)?) {
        this.onDeleteClickCallback = callback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteUserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FavoriteUserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteUserViewHolder, position: Int) {
        val user = getItem(position)
        holder.bind(user)
    }

    inner class FavoriteUserViewHolder(private val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(user: UserEntity) {
            binding.apply {
                Glide.with(ivUserAvatar.context)
                    .load(user.avatarUrl)
                    .into(ivUserAvatar)

                tvUsername.text = user.login
                buttonDelete.visibility = View.VISIBLE

                root.setOnClickListener {
                    onItemClickCallback?.invoke(user)
                }

                buttonDelete.setOnClickListener {
                    onDeleteClickCallback?.invoke(user)
                }
            }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<UserEntity>() {
            override fun areItemsTheSame(
                oldItem: UserEntity,
                newItem: UserEntity,
            ): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: UserEntity,
                newItem: UserEntity,
            ): Boolean = oldItem == newItem
        }
    }
}
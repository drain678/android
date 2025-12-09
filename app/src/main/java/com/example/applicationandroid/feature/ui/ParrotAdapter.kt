package com.example.applicationandroid.feature.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.applicationandroid.databinding.ItemParrotBinding

class ParrotAdapter :
    ListAdapter<ParrotUi, ParrotAdapter.ParrotViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParrotViewHolder {
        val binding = ItemParrotBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ParrotViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ParrotViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ParrotViewHolder(
        private val binding: ItemParrotBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(parrot: ParrotUi) {
            binding.name.text = parrot.displayName
            binding.price.text = parrot.displayPrice
        }
    }

    companion object Diff : DiffUtil.ItemCallback<ParrotUi>() {
        override fun areItemsTheSame(oldItem: ParrotUi, newItem: ParrotUi) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ParrotUi, newItem: ParrotUi) =
            oldItem == newItem
    }
}

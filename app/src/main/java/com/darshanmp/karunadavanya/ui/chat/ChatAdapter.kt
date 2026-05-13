package com.darshanmp.karunadavanya.ui.chat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.darshanmp.karunadavanya.data.model.MessageItem
import com.darshanmp.karunadavanya.databinding.ItemMessageAiBinding
import com.darshanmp.karunadavanya.databinding.ItemMessageUserBinding

class ChatAdapter : ListAdapter<MessageItem, ChatAdapter.MessageViewHolder>(MessageDiffCallback()) {

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).isUser) VIEW_TYPE_USER else VIEW_TYPE_AI
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == VIEW_TYPE_USER) {
            val binding = ItemMessageUserBinding.inflate(inflater, parent, false)
            MessageViewHolder.UserViewHolder(binding)
        } else {
            val binding = ItemMessageAiBinding.inflate(inflater, parent, false)
            MessageViewHolder.AiViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    sealed class MessageViewHolder(binding: ViewBinding) : RecyclerView.ViewHolder(binding.root) {
        abstract fun bind(message: MessageItem)

        class UserViewHolder(private val binding: ItemMessageUserBinding) : MessageViewHolder(binding) {
            override fun bind(message: MessageItem) {
                binding.tvMessage.text = message.text
            }
        }

        class AiViewHolder(private val binding: ItemMessageAiBinding) : MessageViewHolder(binding) {
            override fun bind(message: MessageItem) {
                binding.tvMessage.text = message.text
                if (message.isError) {
                    binding.tvMessage.setTextColor(android.graphics.Color.RED)
                } else {
                    binding.tvMessage.setTextColor(android.graphics.Color.BLACK)
                }
            }
        }
    }

    class MessageDiffCallback : DiffUtil.ItemCallback<MessageItem>() {
        override fun areItemsTheSame(oldItem: MessageItem, newItem: MessageItem): Boolean {
            return oldItem.timestamp == newItem.timestamp
        }

        override fun areContentsTheSame(oldItem: MessageItem, newItem: MessageItem): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val VIEW_TYPE_USER = 1
        private const val VIEW_TYPE_AI = 2
    }
}

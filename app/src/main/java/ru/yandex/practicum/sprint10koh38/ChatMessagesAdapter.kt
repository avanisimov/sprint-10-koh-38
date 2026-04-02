package ru.yandex.practicum.sprint10koh38

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class ChatMessagesAdapter(
    val items: List<ChatMessage>
) : RecyclerView.Adapter<ChatMessageBaseViewHolder>() {

    companion object {
        const val VIEW_TYPE_IN = 1
        const val VIEW_TYPE_OUT = 2
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChatMessageBaseViewHolder {
        Log.d("TAG", "onCreateViewHolder: parent=$parent")
        return when (viewType) {
            VIEW_TYPE_IN -> ChatMessageInViewHolder(parent)
            VIEW_TYPE_OUT -> ChatMessageOutViewHolder(parent)
            else -> throw IllegalStateException("There is no holder for $viewType")
        }
    }

    override fun onBindViewHolder(
        holder: ChatMessageBaseViewHolder,
        position: Int
    ) {
        holder.bind(items[position])
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position].direction) {
            ChatMessage.Direction.IN -> VIEW_TYPE_IN
            ChatMessage.Direction.OUT -> VIEW_TYPE_OUT
            else -> VIEW_TYPE_OUT
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

}

abstract class ChatMessageBaseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    abstract fun bind(message: ChatMessage)
}


class ChatMessageInViewHolder(parent: ViewGroup) : ChatMessageBaseViewHolder(
    LayoutInflater
        .from(parent.context)
        .inflate(R.layout.item_chat_message_in, parent, false)
) {

    private val dateFormatter = SimpleDateFormat("H:mm", Locale.getDefault())

    private val tvMessage: TextView = itemView.findViewById(R.id.tvMessage)
    private val tvDate: TextView = itemView.findViewById(R.id.tvDate)

    override fun bind(message: ChatMessage) {
        tvMessage.text = message.messageText
        tvDate.text = dateFormatter.format(message.date)

    }

}
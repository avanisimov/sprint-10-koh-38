package ru.yandex.practicum.sprint10koh38

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Locale


class ChatMessageOutViewHolder(parent: ViewGroup) : ChatMessageBaseViewHolder(
    LayoutInflater
        .from(parent.context)
        .inflate(R.layout.item_chat_message_out, parent, false)
) {

    private val dateFormatter = SimpleDateFormat("H:mm", Locale.getDefault())

    private val tvMessage: TextView = itemView.findViewById(R.id.tvMessage)
    private val tvDate: TextView = itemView.findViewById(R.id.tvDate)
    private val ivStatus: ImageView = itemView.findViewById(R.id.ivStatus)

    override fun bind(message: ChatMessage) {
        tvMessage.text = message.messageText
        tvDate.text = dateFormatter.format(message.date)
        ivStatus.setImageResource(
            when (message.status) {
                ChatMessage.Status.SENT -> R.drawable.ic_sent
                ChatMessage.Status.DELIVERED -> R.drawable.ic_delivered
                ChatMessage.Status.READ -> R.drawable.ic_read
            }
        )
    }

}

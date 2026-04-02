package ru.yandex.practicum.sprint10koh38

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Date

class MainActivity : AppCompatActivity() {

    private val chatMessages = mutableListOf<ChatMessage>()
    private val chatAdapter = ChatMessagesAdapter(chatMessages)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            v.setPadding(
                systemBars.left, systemBars.top, systemBars.right,
                if (ime.bottom > 0) {
                    ime.bottom
                } else {
                    systemBars.bottom
                }
            )
            insets
        }

        val rvItems: RecyclerView = findViewById(R.id.rvItems)
//        rvItems.layoutManager = LinearLayoutManager(this)
        rvItems.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = chatAdapter
        }

        val etMessage: EditText = findViewById(R.id.etMessage)
        val ivAction: ImageView = findViewById(R.id.ivAction)
        etMessage.addTextChangedListener {
            ivAction.setImageResource(
                if (it.isNullOrEmpty()) {
                    R.drawable.ic_audio
                } else {
                    R.drawable.ic_send
                }
            )
        }
        ivAction.setOnClickListener {
            val newMessageText = etMessage.text?.toString()
            if (!newMessageText.isNullOrEmpty()) {
                chatMessages.add(
                    ChatMessage(
                        messageText = newMessageText,
                        direction = ChatMessage.Direction.OUT,
                        date = Date(),
                        status = ChatMessage.Status.SENT
                    )
                )
                chatAdapter.notifyItemInserted(chatMessages.lastIndex)
                etMessage.setText("")
                rvItems.postDelayed({
                    val deliveredMessage = chatMessages.last()
                        .copy(status = ChatMessage.Status.DELIVERED)
                    chatMessages[chatMessages.lastIndex] = deliveredMessage
                    chatAdapter.notifyItemChanged(chatMessages.lastIndex)
                }, 1000)

                rvItems.postDelayed({
                    val deliveredMessage = chatMessages.last()
                        .copy(status = ChatMessage.Status.READ)
                    chatMessages[chatMessages.lastIndex] = deliveredMessage
                    chatAdapter.notifyItemChanged(chatMessages.lastIndex)
                }, 2000)

                rvItems.postDelayed({
                    chatMessages.add(
                        ChatMessage(
                            messageText = "ok, $newMessageText",
                            direction = ChatMessage.Direction.IN,
                            date = Date(),
                            status = ChatMessage.Status.SENT
                        )
                    )
                    chatAdapter.notifyItemInserted(chatMessages.lastIndex)
                }, 3000)
            }
        }
    }
}

data class ChatMessage(
    val messageText: String,
    val direction: Direction,
//    val date: Long = System.currentTimeMillis(),
    val date: Date = Date(),
    val status: Status,
) {
    enum class Direction {
        IN, OUT
    }

    enum class Status {
        SENT,
        DELIVERED,
        READ
    }
}




package vcmsa.projects.chatbotprac

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var chatRecyclerView: RecyclerView
    private lateinit var messageInput: EditText
    private lateinit var chatAdapter: Adapter

    private val messages = mutableListOf<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        chatRecyclerView = findViewById(R.id.chatRecyclerView)
        messageInput = findViewById(R.id.messageInput)

        chatAdapter = Adapter(messages) { option ->
            addUserMessage(option)
            getBotResponse(option)
        }

        chatRecyclerView.layoutManager = LinearLayoutManager(this)
        chatRecyclerView.adapter = chatAdapter

        // Start conversation
        addBotMessage("Hi there! What would you like to know?", listOf("What is Cancer?", "Types of Cancer", "Different Blood Disorders\n", "Referral Pathways", "Myths and Stigma's", "Restart"))

        // Handle Enter key or send via IME action
        messageInput.setOnEditorActionListener { _, _, _ ->
            val inputText = messageInput.text.toString().trim()
            if (inputText.isNotEmpty()) {
                addUserMessage(inputText)
                getBotResponse(inputText)
                messageInput.text.clear()
            }
            true
        }
    }

    private fun addUserMessage(text: String) {
        messages.add(Message(text, true))
        chatAdapter.notifyItemInserted(messages.size - 1)
        scrollToBottom()
    }

    private fun addBotMessage(text: String, options: List<String>? = null) {
        messages.add(Message(text, false, options))
        chatAdapter.notifyItemInserted(messages.size - 1)
        scrollToBottom()
    }

    private fun scrollToBottom() {
        chatRecyclerView.scrollToPosition(messages.size - 1)
    }

    private fun getBotResponse(userInput: String) {
        Handler(Looper.getMainLooper()).postDelayed({
            when (userInput.lowercase()) {
                "what is cancer?" -> addBotMessage(
                    "Cancer is a group of diseases involving abnormal cell growth with the potential to invade or spread to other parts of the body.",
                    listOf("Types of Cancer", "Different Blood Disorders", "Referral Pathways", "Myths and Stigma's", "Restart")
                )
                "types of cancer" -> addBotMessage(
                    "There are many types of cancer, including breast, lung, prostate, and colorectal cancer. Each type behaves differently.",
                    listOf("What is Cancer?", "Different Blood Disorders", "Referral Pathways", "Myths and Stigma's", "Restart")
                )
                "different blood disorders" -> addBotMessage(
                    "Blood disorders include anemia, clotting disorders, and leukemia among others.",
                    listOf("What is Cancer?", "Types of Cancer", "Referral Pathways", "Myths and Stigma's", "Restart")
                )
                "referral pathways" -> addBotMessage(
                    "Referral pathways guide patients from diagnosis to treatment with appropriate healthcare providers.",
                    listOf("What is Cancer?", "Types of Cancer", "Different Blood Disorders", "Myths and Stigma's", "Restart")
                )
                "myths and stigma's" -> addBotMessage(
                    "Many myths surround cancer, such as it being contagious. Stigma can affect patients' willingness to seek help.",
                    listOf("What is Cancer?", "Types of Cancer", "Different Blood Disorders", "Referral Pathways", "Restart")
                )
                "restart" -> {
                    messages.clear()
                    chatAdapter.notifyDataSetChanged()
                    addBotMessage(
                        "Restarted. What would you like to do?",
                        listOf("What is Cancer?", "Types of Cancer", "Different Blood Disorders", "Referral Pathways", "Myths and Stigma's", "Restart")
                    )
                }
                else -> addBotMessage(
                    "I'm sorry, I didn't understand that. Try one of these:",
                    listOf("What is Cancer?", "Types of Cancer", "Different Blood Disorders", "Referral Pathways", "Myths and Stigma's", "Restart")
                )
            }
        }, 800)
    }

}
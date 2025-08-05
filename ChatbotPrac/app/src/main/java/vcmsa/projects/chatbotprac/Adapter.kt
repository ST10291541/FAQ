package vcmsa.projects.chatbotprac

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Adapter(
    private val messages: MutableList<Message>,
    private val onOptionClicked: (String) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_USER = 0
        const val TYPE_BOT = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].isUser) TYPE_USER else TYPE_BOT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_USER) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_user_message, parent, false)
            UserViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_bot_message, parent, false)
            BotViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        if (holder is UserViewHolder) {
            holder.bind(message)
        } else if (holder is BotViewHolder) {
            holder.bind(message)
        }
    }

    override fun getItemCount(): Int = messages.size

    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val userText: TextView = itemView.findViewById(R.id.userMessage)
        fun bind(message: Message) {
            userText.text = message.text
        }
    }

    inner class BotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val botText: TextView = itemView.findViewById(R.id.botMessage)
        private val optionContainer: GridLayout = itemView.findViewById(R.id.optionContainer)

        fun bind(message: Message) {
            botText.text = message.text
            optionContainer.removeAllViews()

            if (!message.options.isNullOrEmpty()) {
                optionContainer.visibility = View.VISIBLE
                optionContainer.columnCount = 3 // Ensure 3 columns

                message.options.forEach { option ->
                    val button = Button(itemView.context).apply {
                        text = option
                        textSize = 14f
                        setOnClickListener {
                            onOptionClicked(option)
                        }
                        layoutParams = GridLayout.LayoutParams().apply {
                            width = 0
                            height = GridLayout.LayoutParams.WRAP_CONTENT
                            columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                            setMargins(8, 8, 8, 8)  // Optional: spacing between buttons
                        }
                        isAllCaps = false
                    }
                    optionContainer.addView(button)
                }
            } else {
                optionContainer.visibility = View.GONE
            }
        }
    }
}

package vcmsa.projects.chatbotprac

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Adapter(private val list: List<Model>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val USER_VIEW = 0
        private const val BOT_VIEW = 1
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            USER_VIEW -> {
                val view = inflater.inflate(R.layout.item_user_message, parent, false)
                UserViewHolder(view)
            }

            BOT_VIEW -> {
                val view = inflater.inflate(R.layout.item_bot_message, parent, false)
                BotViewHolder(view)
            }

            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = list[position]
        when (holder) {
            is UserViewHolder -> holder.userTV.text = item.message
            is BotViewHolder -> holder.botTV.text = item.message
        }
    }

    override fun getItemCount(): Int = list.size

    override fun getItemViewType(position: Int): Int {
        return when (list[position].sender.lowercase()) {
            "user" -> USER_VIEW
            "bot" -> BOT_VIEW
            else -> -1
        }
    }

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val userTV: TextView = itemView.findViewById(R.id.idTVUser)
    }

    class BotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val botTV: TextView = itemView.findViewById(R.id.idTVBot)
    }
}

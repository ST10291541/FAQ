package vcmsa.projects.chatbotprac

data class Message(
    val text: String,
    val isUser: Boolean,
    val options: List<String>? = null // Optional quick replies
)

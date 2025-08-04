package vcmsa.projects.chatbotprac

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var button1: Button
    private lateinit var button2: Button
    private lateinit var textViewInfo1: TextView
    private lateinit var textViewInfo2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        button1 = findViewById(R.id.button1)
        button2 = findViewById(R.id.button2)
        textViewInfo1 = findViewById(R.id.textViewInfo1)
        textViewInfo2 = findViewById(R.id.textViewInfo2)

        textViewInfo1.visibility = View.GONE
        textViewInfo2.visibility = View.GONE

        button1.setOnClickListener {
            textViewInfo2.visibility = View.GONE
            textViewInfo1.visibility = View.VISIBLE
            textViewInfo1.text = "Cancer is a group of diseases involving abnormal cell growth with the potential to invade or spread to other parts of the body."
        }

        button2.setOnClickListener {
            textViewInfo1.visibility = View.GONE
            textViewInfo2.visibility = View.VISIBLE
            textViewInfo2.text = "Fatigue, swelling, weight loss, pain etc."
        }
    }
}

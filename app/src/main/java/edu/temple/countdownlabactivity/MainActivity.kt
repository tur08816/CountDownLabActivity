package edu.temple.countdownlabactivity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val tag = "main"


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val intput = findViewById<EditText>(R.id.secondsInput)
        val button = findViewById<Button>(R.id.button)
        button.setOnClickListener {
            val text = intput.text?.toString()?.trim()
            val sec = text?.toIntOrNull()

            if(sec == null || sec <0){
                Log.w(tag, "Invalid seconds: $text")
                intput.error = "enter non negative val"
                return@setOnClickListener
            }

            val intent = Intent(this, Countdownservice::class.java)
                .putExtra(Countdownservice.EXTRA_SECONDS, sec)
            startService(intent)

        }
    }
}
package com.example.valentines1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var heart: ImageView
    private lateinit var editText: EditText
    private lateinit var button: Button
    private lateinit var message: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        heart = findViewById(R.id.heart)
        editText = findViewById(R.id.editText)
        button = findViewById(R.id.button)
        message = findViewById(R.id.message)

        button.setOnClickListener {
            heart.visibility = View.VISIBLE
            editText.visibility= View.INVISIBLE
            message.visibility = View.VISIBLE
            val person = editText.text.toString()
            message.text = "Happy Valentines $person !!!"
        }
    }
}
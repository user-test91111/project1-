package com.example.searchproject

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val intentProfile = Intent(this, ProfileActivity::class.java)
        val profileButton = findViewById<ImageButton>(R.id.profilebutton)
        profileButton.setOnClickListener { startActivity(intentProfile) }

        val intentHistory = Intent(this, HistoryActivity::class.java)
        val historyButton = findViewById<ImageButton>(R.id.historyButton)
        historyButton.setOnClickListener { startActivity(intentHistory) }

        val editText = findViewById<EditText>(R.id.searchLabel)
        val intent = Intent(this, MainActivity2::class.java)
        intent.putExtra("Key", editText.text)
        val button = findViewById<Button>(R.id.button)
        button.setOnClickListener { startActivity(intent) }

    }
}
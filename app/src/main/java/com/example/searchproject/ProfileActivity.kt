package com.example.searchproject

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.profile_activity)

        val intentSearch = Intent(this, MainActivity::class.java)
        val searchButton = findViewById<ImageButton>(R.id.searchButton2)
        searchButton.setOnClickListener { startActivity(intentSearch) }

        val intentHistory = Intent(this, HistoryActivity::class.java)
        val historyButton = findViewById<ImageButton>(R.id.historyButton2)
        historyButton.setOnClickListener { startActivity(intentHistory) }

        val intentEditor = Intent(this, EditProfileActivity::class.java)
        val editorButton = findViewById<Button>(R.id.profileEditButton)
        editorButton.setOnClickListener { startActivity(intentEditor) }
    }
}
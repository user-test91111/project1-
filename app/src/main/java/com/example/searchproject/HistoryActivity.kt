package com.example.searchproject

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity

class HistoryActivity :  AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.history_activity)

        val intentSearch = Intent(this, MainActivity::class.java)
        val searchButton = findViewById<ImageButton>(R.id.searchButton3)
        searchButton.setOnClickListener { startActivity(intentSearch) }

        val intentProfile = Intent(this, ProfileActivity::class.java)
        val profileButton = findViewById<ImageButton>(R.id.profilebutton3)
        profileButton.setOnClickListener { startActivity(intentProfile) }
    }
}
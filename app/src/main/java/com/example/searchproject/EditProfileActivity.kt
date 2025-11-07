package com.example.searchproject

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditProfileActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val intentProfile = Intent(this, ProfileActivity::class.java)
        val profileButton = findViewById<Button>(R.id.exitEditor)
        profileButton.setOnClickListener { startActivity(intentProfile) }
    }
    override fun onPause() {
        super.onPause()

        val editName = findViewById<EditText>(R.id.editorNameEnter)
        Log.v("ProfileName", editName.text.toString())

        val editContacts = findViewById<EditText>(R.id.editorContactsEnter)
        Log.v("ProfileContacts", editContacts.text.toString())

        val editFilm = findViewById<EditText>(R.id.editorFilmEnter)
        Log.v("ProfileContacts", editFilm.text.toString())
    }
}
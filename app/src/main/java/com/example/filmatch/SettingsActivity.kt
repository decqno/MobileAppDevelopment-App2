package com.example.filmatch

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.edit

class SettingsActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val genre = findViewById<Spinner>(R.id.spinnerGenre)
        val savepref = findViewById<Button>(R.id.btnSave)
        val backhome = findViewById<Button>(R.id.btnBack)
        val sharedPreferences = getSharedPreferences("MoviePrefs", MODE_PRIVATE)

        genre.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("Action", "Romance", "Comedy", "Horror"))

        backhome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        savepref.setOnClickListener {
            sharedPreferences.edit {
                putString("genre", genre.selectedItem.toString())
            }

            Toast.makeText(this, "Preferences Saved!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
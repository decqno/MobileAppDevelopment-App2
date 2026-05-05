package com.example.filmatch

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MovieActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_movie)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val title = findViewById<TextView>(R.id.textTitle)
        val backHome = findViewById<TextView>(R.id.btnBack2)
        val prefs = getSharedPreferences("MoviePrefs", MODE_PRIVATE)
        val genre = prefs.getString("genre", "Action")

        title.text = findFilm(genre)

        backHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }

    fun findFilm(genre: String?): String {
        return when (genre) {
            "Action" -> {
                ("Mission: Impossible (1996)")
            }
            "Romance" -> {
                ("How To Lose A Guy In 10 Days (2003)")
            }
            "Horror" -> {
                ("Jigsaw (2017)")
            }
            else -> {
                ("White Chicks (2004)")
            }
        }
    }
}
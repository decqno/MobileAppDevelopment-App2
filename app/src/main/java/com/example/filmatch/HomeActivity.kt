package com.example.filmatch

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recommend = findViewById<Button>(R.id.btnRec)
        val preference = findViewById<Button>(R.id.btnPref)

        recommend.setOnClickListener {
            startActivity(Intent(this, MovieActivity::class.java))
        }

        preference.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        showInstructions()
    }

    fun showInstructions() {
        AlertDialog.Builder(this)
            .setTitle("Instructions")
            .setMessage("1. Set your preferences\n2. Click get recommendations\n3. Enjoy the movie!")
            .setPositiveButton("Got it!") {dialog, _ -> dialog.dismiss()}
            .show()
    }
}
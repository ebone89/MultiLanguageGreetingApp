package com.example.multilanguagegreetingapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Declare view references
    private lateinit var tvGreeting: TextView
    private lateinit var tvMessage: TextView
    private lateinit var tvDetectedLanguage: TextView
    private lateinit var btnRefresh: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect views to their XML ids
        tvGreeting = findViewById(R.id.tvGreeting)
        tvMessage = findViewById(R.id.tvMessage)
        tvDetectedLanguage = findViewById(R.id.tvDetectedLanguage)
        btnRefresh = findViewById(R.id.btnRefresh)

        // Display greeting when app launches
        displayGreeting()

        // Refresh greeting when button is pressed
        btnRefresh.setOnClickListener {
            displayGreeting()
        }
    }

    private fun displayGreeting() {
        // Get the device's current language code
        val languageCode = Locale.getDefault().language

        if (languageCode == "es") {
            tvGreeting.text = getString(R.string.greeting_spanish)
            tvMessage.text = getString(R.string.message_spanish)
            tvDetectedLanguage.text = getString(R.string.detected_language)
        } else {
            tvGreeting.text = getString(R.string.greeting_english)
            tvMessage.text = getString(R.string.message_english)
            tvDetectedLanguage.text = getString(R.string.detected_language)
        }
    }
}
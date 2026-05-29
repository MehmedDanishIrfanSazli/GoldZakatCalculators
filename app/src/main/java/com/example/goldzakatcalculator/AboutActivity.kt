package com.example.goldzakatcalculator

import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        supportActionBar?.title = "About"

        val githubLink = findViewById<TextView>(R.id.tvGithubLink)
        githubLink.movementMethod = LinkMovementMethod.getInstance()
    }
}
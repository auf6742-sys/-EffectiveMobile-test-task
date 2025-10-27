package com.example.effectivemobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class EntryCheck : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
     val oblacko = getSharedPreferences("papka", MODE_PRIVATE)
        val key = oblacko.getBoolean("key", true)
        val key2 = File(cacheDir,"key2").exists()
        if (key || !key2) {
            oblacko.edit().putBoolean("key", false).apply()
            File(cacheDir,"key2").createNewFile()
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
        } else {
            val intent2 = Intent(this, LoginActivity::class.java)
            startActivity(intent2)
        }
        finish()
    }

    }

package com.example.watch

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.widget.AppCompatImageButton

class MainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)
        val btnnext = findViewById<androidx.appcompat.widget.AppCompatImageButton>(R.id.next)
        val btnnexttwo = findViewById<androidx.appcompat.widget.AppCompatImageButton>(R.id.nexttwo)
        val btnizbrannoe = findViewById<androidx.appcompat.widget.AppCompatImageButton>(R.id.Izbrannoe)
        btnnext.setOnClickListener{
            val intent = Intent(this@MainScreenActivity, ChatListScreenActivity::class.java)
            startActivity(intent)
        }
        btnnexttwo.setOnClickListener{
            val intent = Intent(this@MainScreenActivity, ChatListScreenActivity::class.java)
            startActivity(intent)
        }
        btnizbrannoe.setOnClickListener{
            val intent = Intent(this@MainScreenActivity, MoviesScreenActivity::class.java)
            startActivity(intent)
        }
    }
}
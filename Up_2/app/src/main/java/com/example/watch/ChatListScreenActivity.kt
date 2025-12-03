package com.example.watch

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView

class ChatListScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)
        val chatListView = findViewById<ListView>(R.id.chatListView)

        val chatItems = arrayOf(
            getString(R.string.Lucifer),
            getString(R.string.The_Witcher),
            getString(R.string.LOST),
            getString(R.string.The_Magicans)
        )

        // Адаптер с кастомным layout'ом
        val adapter = ArrayAdapter(
            this,
            R.layout.item_chat, // наш кастомный layout
            chatItems
        )

        chatListView.adapter = adapter
    }
}
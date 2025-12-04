package com.example.watch

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import okhttp3.*
import java.io.IOException

class MoviesScreenActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MovieAdapter
    private val client = OkHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies_screen)

        recyclerView = findViewById(R.id.moviesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadMovies()
        val btnBack = findViewById<Button>(R.id.btn_back)
        btnBack.setOnClickListener {
            onBackPressed()
        }
    }

    private fun loadMovies() {
        val apiKey = "c9f089cd"
        val url = "https://www.omdbapi.com/?s=Last&apikey=$apiKey"

        val request = Request.Builder().url(url).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(this@MoviesScreenActivity, "Ошибка сети", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                if (response.isSuccessful) {
                    val responseData = response.body?.string()
                    val gson = Gson()
                    val movieResponse = gson.fromJson(responseData, MovieResponse::class.java)

                    runOnUiThread {
                        if (movieResponse.Response == "True") {
                            adapter = MovieAdapter(movieResponse.Search ?: emptyList())
                            recyclerView.adapter = adapter
                        } else {
                            Toast.makeText(this@MoviesScreenActivity, "Фильмы не найдены", Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    runOnUiThread {
                        Toast.makeText(this@MoviesScreenActivity, "Ошибка сервера", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        })
    }
}
data class MovieResponse(
    val Response: String,
    val Search: List<Movie>?
)
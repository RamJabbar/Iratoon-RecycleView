package com.example.iratoon_rv

import android.media.Rating
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

class AnimeDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_anime_detail)

        val imgPoster = findViewById<ImageView>(R.id.imgViewPoster)
        val tvJudul = findViewById<TextView>(R.id.tvTitle)
        val tvRating = findViewById<TextView>(R.id.tvRating)
        val tvGenre = findViewById<TextView>(R.id.tvGenre)
        val tvSinopsis = findViewById<TextView>(R.id.tvSinopsis)

        val judul = intent.getStringExtra("title")
        val img = intent.getIntExtra("img", 0)
        val rating = intent.getStringExtra("rating")
        val genre = intent.getStringExtra("genre")
        val sinopsis = intent.getStringExtra("sinopsis")



        tvJudul.text = judul
        tvRating.text = rating
        tvGenre.text = genre
        tvSinopsis.text = sinopsis

        Glide.with(this)
            .load(img)
            .into(imgPoster)
        }
    }

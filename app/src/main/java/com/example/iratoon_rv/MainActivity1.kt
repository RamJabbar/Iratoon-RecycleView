package com.example.iratoon_rv

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.helper.widget.Grid
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.iratoon_rv.adapter.AnimePopularAdapter
import com.example.iratoon_rv.adapter.AnimeTerbaruAdapter
import com.example.iratoon_rv.data.AnimeDummyData

class MainActivity1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
            val recyclerViewPopular = findViewById<RecyclerView>(R.id.rvPopular)
            recyclerViewPopular.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
            val recyclerviewadapter = AnimePopularAdapter(AnimeDummyData.AnimePopular)
            recyclerViewPopular.adapter = recyclerviewadapter

        val recyclerViewTerbaru = findViewById<RecyclerView>(R.id.rvTerbaru)
        recyclerViewTerbaru.layoutManager = GridLayoutManager(this, 3)
        val recyclerviewadapter2 = AnimeTerbaruAdapter(AnimeDummyData.AnimeTerbaru)
        recyclerViewTerbaru.adapter = recyclerviewadapter2

        }







    }

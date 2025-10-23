package com.example.WallpaperApp.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.WallpaperApp.R
import com.example.WallpaperApp.adapter.WallpaperAdapter
import com.example.WallpaperApp.model.wallpaper

class MainActivity : AppCompatActivity() {
    private var selectdwallpaper: wallpaper? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        val wallpapers = mutableListOf(
            wallpaper(R.drawable.hinh1),
            wallpaper(R.drawable.hinh2),
            wallpaper(R.drawable.hinh3),
            wallpaper(R.drawable.hinh4),
            wallpaper(R.drawable.hinh5),
            wallpaper(R.drawable.hinh6),

        )
        // Thiết lập RecyclerView
        recyclerView.apply {
            setHasFixedSize(true)
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = WallpaperAdapter(wallpapers) { selected ->
                selectdwallpaper = selected
            }
        }

    }
}
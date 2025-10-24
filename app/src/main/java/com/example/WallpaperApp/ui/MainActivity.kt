package com.example.WallpaperApp.ui

import com.example.WallpaperApp.utils.FileUtils
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.WallpaperApp.R
import com.example.WallpaperApp.adapter.WallpaperAdapter
import com.example.WallpaperApp.ads.RewardedAdHelper
import com.example.WallpaperApp.model.wallpaper
import com.google.android.gms.ads.MobileAds


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        MobileAds.initialize(this) {}

        RewardedAdHelper.loadAd(this)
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
            adapter = WallpaperAdapter(this@MainActivity,wallpapers) { selected ->
                RewardedAdHelper.showAd(this@MainActivity) {
                    FileUtils.saveDrawableToGallery(this@MainActivity,selected.imageResId)
                }

            }
        }

    }



}
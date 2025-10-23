package com.example.WallpaperApp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.WallpaperApp.R
import com.example.WallpaperApp.model.wallpaper

class WallpaperAdapter(
    private val wallpapers: List<wallpaper>,
    private val onItemClick: (wallpaper) -> Unit
) : RecyclerView.Adapter<WallpaperAdapter.WallpaperViewHolder>() {

    inner class WallpaperViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imgWallpaper)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WallpaperViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wallpaper, parent, false)
        return WallpaperViewHolder(view)
    }

    override fun onBindViewHolder(holder: WallpaperViewHolder, position: Int) {
        val wallpaper = wallpapers[position]
        holder.imageView.setImageResource(wallpaper.imageResId) // lấy từ model
        holder.itemView.setOnClickListener {
            onItemClick(wallpaper)
        }
    }

    override fun getItemCount(): Int = wallpapers.size
}

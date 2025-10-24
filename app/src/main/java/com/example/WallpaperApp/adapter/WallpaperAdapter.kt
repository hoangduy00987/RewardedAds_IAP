package com.example.WallpaperApp.adapter

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.WallpaperApp.R
import com.example.WallpaperApp.model.wallpaper

class WallpaperAdapter(
    private val activity: Activity,
    private val wallpapers: List<wallpaper>,
    private val onDownload: (wallpaper) -> Unit
) : RecyclerView.Adapter<WallpaperAdapter.WallpaperViewHolder>() {

    inner class WallpaperViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imgWallpaper)
        val btnDownload: ImageView = itemView.findViewById(R.id.btnDownload)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WallpaperViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wallpaper, parent, false)
        return WallpaperViewHolder(view)
    }

    override fun onBindViewHolder(holder: WallpaperViewHolder, position: Int) {
        val wallpaper = wallpapers[position]
        holder.imageView.setImageResource(wallpaper.imageResId) // lấy từ model
        val params = holder.itemView.layoutParams as ViewGroup.MarginLayoutParams
        if (position == 0 || position == 1) {
            params.topMargin = 25.dpToPx(holder.itemView.context)
        } else {
            params.topMargin = 0
        }
        holder.itemView.layoutParams = params
        holder.btnDownload.setOnClickListener {
            showOptions(
                holder.itemView.context,
                onWatchAd = { onDownload(wallpaper) },
                onUpgrade = { Toast.makeText(holder.itemView.context, "Upgrade clicked", Toast.LENGTH_SHORT).show() }
            )
        }
    }

    fun showOptions(
        context: Context,
        onWatchAd: () -> Unit,
        onUpgrade: () -> Unit
    ) {
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_option, null)
        val dialog = AlertDialog.Builder(context).setView(view).create()

        view.findViewById<Button>(R.id.btnWatch).setOnClickListener{
        dialog.dismiss()
            onWatchAd()
        }

        view.findViewById<Button>(R.id.btnUpgrade).setOnClickListener {
            dialog.dismiss()
            onUpgrade()
        }

        dialog.show()
    }

    override fun getItemCount(): Int = wallpapers.size
    private fun Int.dpToPx(context: Context): Int {
        return (this * context.resources.displayMetrics.density).toInt()
    }
}

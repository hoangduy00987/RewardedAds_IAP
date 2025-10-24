package com.example.WallpaperApp.utils

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

object FileUtils {
    fun saveDrawableToGallery(context: Context, imageResId: Int) {
        try {
            // Chuyển drawable thành Bitmap
            val bitmap = BitmapFactory.decodeResource(context.resources, imageResId)
            val filename = "wallpaper_${System.currentTimeMillis()}.jpg"

            // Tùy Android version mà chọn cách lưu
            val fos: OutputStream?
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Android 10 trở lên: dùng MediaStore
                val contentValues = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, filename)
                    put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                    put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/WallpaperApp")
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }

                val imageUri = context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
                fos = imageUri?.let { context.contentResolver.openOutputStream(it) }

                contentValues.clear()
                contentValues.put(MediaStore.Images.Media.IS_PENDING, 0)
                if (imageUri != null) {
                    context.contentResolver.update(imageUri, contentValues, null, null)
                }
            } else {
                // 👉 Android 9 trở xuống: lưu trực tiếp vào thư mục
                val imagesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString() + "/WallpaperApp"
                val file = File(imagesDir)
                if (!file.exists()) file.mkdirs()
                val image = File(file, filename)
                fos = FileOutputStream(image)
            }

            // Ghi bitmap vào file
            fos?.use {
                bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, it)
                Toast.makeText(context, "Tải ảnh thành công", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Lỗi khi tải ảnh", Toast.LENGTH_SHORT).show()
        }

    }
}
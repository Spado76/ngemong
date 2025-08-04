package com.klinikpkpjawa3.ngemong

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.github.chrisbanes.photoview.PhotoView

class FullScreenImageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_full_screen_image)

        val photoView = findViewById<PhotoView>(R.id.fullScreenImageView)
        val kategoriTextView = findViewById<TextView>(R.id.kategoriTextView)

        val imageUrl = intent.getStringExtra("image_url")
        val imageResId = intent.getIntExtra("imageResId", -1)
        val kategori = intent.getStringExtra("kategori")

        // Tampilkan kategori jika ada
        kategoriTextView.text = kategori?.replaceFirstChar { it.uppercase() } ?: "Foto"

        when {
            !imageUrl.isNullOrBlank() -> {
                Glide.with(this)
                    .load(imageUrl)
//                    .placeholder(R.drawable.ic_image_placeholder)
//                    .error(R.drawable.ic_image_broken)
                    .into(photoView)
            }
            imageResId != -1 -> {
                photoView.setImageResource(imageResId)
            }
            else -> {
                Toast.makeText(this, "Gambar tidak ditemukan", Toast.LENGTH_SHORT).show()
                finish()
                return
            }
        }

        photoView.setOnClickListener {
            finish()
        }
    }
}

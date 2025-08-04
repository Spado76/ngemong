package com.klinikpkpjawa3.ngemong.adapters

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.klinikpkpjawa3.ngemong.FullScreenImageActivity
import com.klinikpkpjawa3.ngemong.R

class MonitoringRusunPhotosAdapter(private val photoPaths: List<String>) :
    RecyclerView.Adapter<MonitoringRusunPhotosAdapter.PhotoViewHolder>() {

    inner class PhotoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val photoImageView: ImageView = itemView.findViewById(R.id.photoImageView)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val photoUri = photoPaths[position]
                    val intent = Intent(itemView.context, FullScreenImageActivity::class.java).apply {
                        putExtra("image_uri", photoUri)
                    }
                    itemView.context.startActivity(intent)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_monitoring_rusun_photo, parent, false)
        return PhotoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PhotoViewHolder, position: Int) {
        val photoUri = photoPaths[position]
        Glide.with(holder.itemView.context)
            .load(Uri.parse(photoUri))
            .placeholder(R.drawable.ic_document) // Placeholder while loading
            .error(R.drawable.ic_warning_red) // Error image if loading fails
            .centerCrop()
            .into(holder.photoImageView)
    }

    override fun getItemCount(): Int = photoPaths.size
}

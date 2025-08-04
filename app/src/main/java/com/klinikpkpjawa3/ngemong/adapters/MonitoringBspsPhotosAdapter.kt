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

data class MonitoringBspsPhotoItem(
    val title: String, // Keep title for potential future use or context
    val uriString: String?
)

class MonitoringBspsPhotosAdapter(
    private val photoList: List<MonitoringBspsPhotoItem>
) : RecyclerView.Adapter<MonitoringBspsPhotosAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val photoImageView: ImageView = view.findViewById(R.id.photoImageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_monitoring_bsps_photo, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = photoList[position]

        if (!item.uriString.isNullOrEmpty()) {
            val uri = Uri.parse(item.uriString)
            Glide.with(holder.itemView.context)
                .load(uri)
                .placeholder(R.drawable.ic_document) // Placeholder image
                .error(R.drawable.ic_warning_red) // Error image
                .centerCrop()
                .into(holder.photoImageView)

            holder.photoImageView.setOnClickListener {
                val intent = Intent(holder.itemView.context, FullScreenImageActivity::class.java).apply {
                    putExtra("image_uri", item.uriString)
                }
                holder.itemView.context.startActivity(intent)
            }
        } else {
            holder.photoImageView.setImageResource(R.drawable.ic_document) // Default icon if no image
            holder.photoImageView.scaleType = ImageView.ScaleType.CENTER_INSIDE
            holder.photoImageView.setOnClickListener(null) // Remove click listener if no image
        }
    }

    override fun getItemCount(): Int = photoList.size
}

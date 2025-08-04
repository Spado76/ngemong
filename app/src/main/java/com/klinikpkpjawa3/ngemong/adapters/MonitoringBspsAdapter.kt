package com.klinikpkpjawa3.ngemong.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.klinikpkpjawa3.ngemong.R
import com.klinikpkpjawa3.ngemong.model.MonitoringBspsData

class MonitoringBspsAdapter(
    private var dataList: List<MonitoringBspsData>,
    private val onItemClick: (MonitoringBspsData) -> Unit
) : RecyclerView.Adapter<MonitoringBspsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val namaText: TextView = view.findViewById(R.id.namaText)
        val nikText: TextView = view.findViewById(R.id.nikText)
        val sisaWaktuText: TextView = view.findViewById(R.id.sisaWaktuText)
        val defiasiText: TextView = view.findViewById(R.id.defiasiText)
        val statusText: TextView = view.findViewById(R.id.statusText)
        val statusIndicator: View = view.findViewById(R.id.statusIndicator)
        val detailButton: ImageView = view.findViewById(R.id.detailButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_monitoring_bsps, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = dataList[position]
        holder.namaText.text = data.namaLengkap
        holder.nikText.text = "NIK: ${data.nik}"
        holder.sisaWaktuText.text = "Sisa Waktu ${data.sisaWaktu} Hari"
        holder.defiasiText.text = "Defiasi: ${data.defiasi}%"

        val status = data.getProgresStatus()
        holder.statusText.text = status
        holder.statusIndicator.setBackgroundResource(data.getStatusIndicatorColor())

        holder.itemView.setOnClickListener {
            onItemClick(data)
        }
        holder.detailButton.setOnClickListener {
            onItemClick(data)
        }
    }

    override fun getItemCount(): Int = dataList.size

    fun updateData(newList: List<MonitoringBspsData>) {
        dataList = newList.sortedByDescending { it.createdAt } // Sort by creation time, newest first
        notifyDataSetChanged()
    }
}

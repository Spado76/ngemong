package com.klinikpkpjawa3.ngemong.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.klinikpkpjawa3.ngemong.AdminMonitoringRusunDetailActivity
import com.klinikpkpjawa3.ngemong.R
import com.klinikpkpjawa3.ngemong.model.MonitoringRusunData

class MonitoringRusunAdapter(private var dataList: List<MonitoringRusunData>) :
    RecyclerView.Adapter<MonitoringRusunAdapter.MonitoringRusunViewHolder>() {

    inner class MonitoringRusunViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val namaText: TextView = itemView.findViewById(R.id.namaText)
        val tahunAnggaranText: TextView = itemView.findViewById(R.id.tahunAnggaranText)
        val sisaWaktuText: TextView = itemView.findViewById(R.id.sisaWaktuText)
        val defiasiText: TextView = itemView.findViewById(R.id.defiasiText)
        val statusText: TextView = itemView.findViewById(R.id.statusText)
        val statusIndicator: View = itemView.findViewById(R.id.statusIndicator)
        val detailButton: ImageView = itemView.findViewById(R.id.detailButton)

        init {
            detailButton.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val data = dataList[position]
                    val intent = Intent(itemView.context, AdminMonitoringRusunDetailActivity::class.java).apply {
                        putExtra("monitoring_rusun_id", data.id)
                    }
                    itemView.context.startActivity(intent)
                }
            }
            itemView.setOnClickListener { // Make the whole item clickable
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val data = dataList[position]
                    val intent = Intent(itemView.context, AdminMonitoringRusunDetailActivity::class.java).apply {
                        putExtra("monitoring_rusun_id", data.id)
                    }
                    itemView.context.startActivity(intent)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonitoringRusunViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_monitoring_rusun, parent, false)
        return MonitoringRusunViewHolder(view)
    }

    override fun onBindViewHolder(holder: MonitoringRusunViewHolder, position: Int) {
        val data = dataList[position]
        holder.namaText.text = data.namaRusun
        holder.tahunAnggaranText.text = "Tahun Anggaran ${data.thnAnggaran}"
        holder.sisaWaktuText.text = "Sisa Waktu ${data.sisaWaktu} Hari"
        holder.defiasiText.text = "Defiasi: ${data.defiasi}%"
        holder.statusText.text = data.getProgresStatus()
        holder.statusText.setBackgroundColor(data.getStatusBackgroundColor())
        holder.statusText.setTextColor(data.getStatusTextColor())
        holder.statusIndicator.setBackgroundColor(data.getStatusIndicatorColor())
    }

    override fun getItemCount(): Int = dataList.size

    fun updateData(newList: List<MonitoringRusunData>) {
        dataList = newList
        notifyDataSetChanged()
    }
}

package com.klinikpkpjawa3.ngemong.model

import android.graphics.Color
import java.util.UUID

data class MonitoringRusunData(
    val id: String = UUID.randomUUID().toString(),
    val namaRusun: String,
    val jmlLantai: Int,
    val jmlUnit: Int,
    val jmlTower: Int,
    val tipeRusun: String,
    val thnAnggaran: Int,
    val latitude: Double,
    val longitude: Double,
    val locationAddress: String,
    val provinsi: String,
    val kabupaten: String,
    val kapanewon: String,
    val kelurahan: String,
    val krPenyediaJasa: String,
    val krNamaPenyediaJasa: String,
    val krJabatan: String,
    val krEmail: String,
    val krNohp: String,
    val knPenyediaJasa: String,
    val knNamaPenyediaJasa: String,
    val knJabatan: String,
    val knEmail: String,
    val knNohp: String,
    val dkkrPenyediaJasa: String,
    val dkkrNoTglKontrak: String,
    val dkkrWkPelaksanaan: String,
    val dkkrNilaiKontrak: String,
    val dkknPenyediaJasa: String,
    val dkknNoTglKontrak: String,
    val dkknWkPelaksanaan: String,
    val dkknNilaiKontrak: String,
    val waktuPelaksanaan: Int, // Total hari kerja
    val waktuTerpakai: Int,   // Hari yang sudah terpakai
    val rencana: Int,         // Progres rencana (%)
    val realisasi: Int,       // Progres realisasi (%)
    val permasalahan: String,
    val tindakLanjut: String,
    val photoPaths: List<String>, // List of local URI strings
    val createdAt: Long = System.currentTimeMillis()
) {
    val sisaWaktu: Int
        get() = waktuPelaksanaan - waktuTerpakai

    val defiasi: Int
        get() = realisasi - rencana

    fun getProgresStatus(): String {
        return when {
            realisasi >= rencana && sisaWaktu > 0 -> "Progres Aman"
            realisasi < rencana && sisaWaktu > 0 -> "Progres Perlu Perhatian"
            sisaWaktu <= 0 && realisasi < 100 -> "Progres Minus"
            realisasi >= 100 -> "Proyek Selesai"
            else -> "Status Tidak Diketahui"
        }
    }

    fun getStatusIndicatorColor(): Int {
        return when (getProgresStatus()) {
            "Progres Aman", "Proyek Selesai" -> Color.parseColor("#4CAF50") // Green
            "Progres Perlu Perhatian" -> Color.parseColor("#FFC107") // Yellow
            "Progres Minus" -> Color.parseColor("#F44336") // Red
            else -> Color.parseColor("#9E9E9E") // Gray
        }
    }

    fun getStatusBackgroundColor(): Int {
        return when (getProgresStatus()) {
            "Progres Aman", "Proyek Selesai" -> Color.parseColor("#E8F5E9") // Light Green
            "Progres Perlu Perhatian" -> Color.parseColor("#FFF8E1") // Light Yellow
            "Progres Minus" -> Color.parseColor("#FFEBEE") // Light Red
            else -> Color.parseColor("#F5F5F5") // Light Gray
        }
    }

    fun getStatusTextColor(): Int {
        return when (getProgresStatus()) {
            "Progres Aman", "Proyek Selesai" -> Color.parseColor("#2E7D32") // Dark Green
            "Progres Perhatian" -> Color.parseColor("#FF8F00") // Dark Yellow
            "Progres Minus" -> Color.parseColor("#D32F2F") // Dark Red
            else -> Color.parseColor("#616161") // Dark Gray
        }
    }
}

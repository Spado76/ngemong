package com.klinikpkpjawa3.ngemong.model

import com.klinikpkpjawa3.ngemong.R

data class MonitoringBspsData(
    val id: String,
    val namaLengkap: String,
    val nik: String,
    val noBnpa: String,
    val jenisKelamin: String,
    val noKk: String,
    val noTelepon: String,
    val tahap: String,
    val pendapatan: String,
    val pekerjaan: String,
    val waktuPelaksanaan: Int, // Hari kerja
    val waktuTerpakai: Int, // Hari yang sudah terpakai
    val sisaWaktu: Int, // Otomatis: waktuPelaksanaan - waktuTerpakai
    val rencana: Int, // Progres rencana (%)
    val realisasi: Int, // Progres realisasi (%)
    val defiasi: Int, // Otomatis: rencana - realisasi
    val permasalahan: String,
    val tindakLanjut: String,
    val latitude: Double,
    val longitude: Double,
    val alamatLokasi: String,
    val kapanewon: String,
    val kelurahan: String,
    val padukuhan: String,
    val fotoRangkaAtapUri: String?,
    val fotoKolongUri: String?,
    val fotoPondasiUri: String?,
    val fotoDindingUri: String?,
    val fotoLantaiUri: String?,
    val fotoAtapUri: String?,
    val fotoAksesAirBersihUri: String?,
    val fotoAksesSanitasiUri: String?,
    val agreementChecked: Boolean,
    val namaTfl1: String,
    val namaTfl2: String,
    val createdAt: Long = System.currentTimeMillis() // Timestamp for sorting
) {
    fun getProgresStatus(): String {
        // Logika status progres
        // Jika sisa waktu sudah 0 atau minus, dan realisasi masih jauh dari rencana, maka progres minus
        if (sisaWaktu <= 0 && realisasi < 90) { // Adjusted threshold for "minus"
            return "Progres Minus"
        }
        // Jika realisasi sudah mencapai 90% atau lebih, progres aman
        if (realisasi >= 90) {
            return "Progres Aman"
        }
        // Jika realisasi antara 50% dan 89%, perlu perhatian
        if (realisasi >= 50 && realisasi < 90) {
            return "Progres Perlu Perhatian"
        }
        // Default ke progres minus jika di bawah 50% dan waktu masih ada
        return "Progres Minus"
    }

    fun getStatusIndicatorColor(): Int {
        return when (getProgresStatus()) {
            "Progres Aman" -> R.drawable.bg_circle_green
            "Progres Perlu Perhatian" -> R.drawable.bg_circle_yellow
            "Progres Minus" -> R.drawable.bg_circle_red
            else -> R.drawable.bg_circle_blue_light // Default or unknown status
        }
    }
}

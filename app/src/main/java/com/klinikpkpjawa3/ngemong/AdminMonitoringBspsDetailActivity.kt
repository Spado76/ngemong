package com.klinikpkpjawa3.ngemong

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.klinikpkpjawa3.ngemong.adapters.MonitoringBspsPhotosAdapter
import com.klinikpkpjawa3.ngemong.adapters.MonitoringBspsPhotoItem
import com.klinikpkpjawa3.ngemong.model.MonitoringBspsData
import com.klinikpkpjawa3.ngemong.utils.MonitoringBspsStorageManager

class AdminMonitoringBspsDetailActivity : AppCompatActivity() {

    private lateinit var storageManager: MonitoringBspsStorageManager
    private var monitoringBspsId: String? = null
    private var currentMonitoringData: MonitoringBspsData? = null

    // Views
    private lateinit var progressBar: ProgressBar
    private lateinit var contentLayout: View

    private lateinit var statusIndicator: View
    private lateinit var statusText: TextView

    private lateinit var namaText: TextView
    private lateinit var nikText: TextView
    private lateinit var noBnpaText: TextView
    private lateinit var kelaminText: TextView
    private lateinit var nokkText: TextView
    private lateinit var teleponText: TextView
    private lateinit var tahapText: TextView
    private lateinit var pendapatanText: TextView
    private lateinit var pekerjaanText: TextView

    private lateinit var waktuPelaksanaanText: TextView
    private lateinit var waktuTerpakaiText: TextView
    private lateinit var sisaWaktuText: TextView

    private lateinit var rencanaText: TextView
    private lateinit var realisasiText: TextView
    private lateinit var defiasiText: TextView

    private lateinit var permasalahanText: TextView
    private lateinit var tindakLanjutText: TextView

    private lateinit var alamatText: TextView
    private lateinit var padukahanText: TextView
    private lateinit var kelurahanText: TextView
    private lateinit var kapanewonText: TextView
    private lateinit var latitudeText: TextView
    private lateinit var longitudeText: TextView

    private lateinit var photosRecyclerView: RecyclerView
    private lateinit var hapusButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_monitoring_bsps_detail)

        val toolbarBackButton: ImageView = findViewById(R.id.backButton)
        toolbarBackButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        storageManager = MonitoringBspsStorageManager(this)
        monitoringBspsId = intent.getStringExtra("monitoring_bsps_id")

        // Initialize views
        progressBar = findViewById(R.id.progressBar)
        contentLayout = findViewById(R.id.contentLayout)

        statusIndicator = findViewById(R.id.statusIndicator)
        statusText = findViewById(R.id.statusText)

        namaText = findViewById(R.id.namaText)
        nikText = findViewById(R.id.nikText)
        noBnpaText = findViewById(R.id.noBnpaText)
        kelaminText = findViewById(R.id.kelaminText)
        nokkText = findViewById(R.id.nokkText)
        teleponText = findViewById(R.id.teleponText)
        tahapText = findViewById(R.id.tahapText)
        pendapatanText = findViewById(R.id.pendapatanText)
        pekerjaanText = findViewById(R.id.pekerjaanText)

        waktuPelaksanaanText = findViewById(R.id.waktuPelaksanaanText)
        waktuTerpakaiText = findViewById(R.id.waktuTerpakaiText)
        sisaWaktuText = findViewById(R.id.sisaWaktuText)

        rencanaText = findViewById(R.id.rencanaText)
        realisasiText = findViewById(R.id.realisasiText)
        defiasiText = findViewById(R.id.defiasiText)

        permasalahanText = findViewById(R.id.permasalahanText)
        tindakLanjutText = findViewById(R.id.tindakLanjutText)

        alamatText = findViewById(R.id.alamatText)
        padukahanText = findViewById(R.id.padukahanText)
        kelurahanText = findViewById(R.id.kelurahanText)
        kapanewonText = findViewById(R.id.kapanewonText)
        latitudeText = findViewById(R.id.latitudeText)
        longitudeText = findViewById(R.id.longitudeText)

        photosRecyclerView = findViewById(R.id.photosRecyclerView)
        hapusButton = findViewById(R.id.hapusButton)

        loadMonitoringData()

        hapusButton.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    private fun loadMonitoringData() {
        monitoringBspsId?.let { id ->
            progressBar.visibility = View.VISIBLE
            contentLayout.visibility = View.GONE

            currentMonitoringData = storageManager.getMonitoringDataById(id)

            progressBar.visibility = View.GONE
            if (currentMonitoringData != null) {
                contentLayout.visibility = View.VISIBLE
                displayData(currentMonitoringData!!)
            } else {
                Toast.makeText(this, "Data monitoring tidak ditemukan.", Toast.LENGTH_SHORT).show()
                finish()
            }
        } ?: run {
            Toast.makeText(this, "ID monitoring tidak valid.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun displayData(data: MonitoringBspsData) {
        // Set status
        statusText.text = data.getProgresStatus()
        statusIndicator.setBackgroundResource(data.getStatusIndicatorColor())

        // Data Pribadi
        namaText.text = data.namaLengkap
        nikText.text = data.nik
        noBnpaText.text = data.noBnpa
        kelaminText.text = data.jenisKelamin
        nokkText.text = data.noKk
        teleponText.text = data.noTelepon
        tahapText.text = data.tahap
        pendapatanText.text = data.pendapatan
        pekerjaanText.text = data.pekerjaan

        // Waktu Pelaksanaan
        waktuPelaksanaanText.text = "${data.waktuPelaksanaan} Hari"
        waktuTerpakaiText.text = "${data.waktuTerpakai} Hari"
        sisaWaktuText.text = "${data.sisaWaktu} Hari"

        // Progres Pelaksanaan
        rencanaText.text = "${data.rencana}%"
        realisasiText.text = "${data.realisasi}%"
        defiasiText.text = "${data.defiasi}%"

        // Permasalahan dan Tindak Lanjut
        permasalahanText.text = data.permasalahan
        tindakLanjutText.text = data.tindakLanjut

        // Lokasi
        alamatText.text = data.alamatLokasi
        padukahanText.text = data.padukuhan
        kelurahanText.text = data.kelurahan
        kapanewonText.text = data.kapanewon
        latitudeText.text = data.latitude.toString()
        longitudeText.text = data.longitude.toString()

        // Photos
        val photoItems = mutableListOf<MonitoringBspsPhotoItem>()
        data.fotoRangkaAtapUri?.let { photoItems.add(MonitoringBspsPhotoItem("Rangka Atap", it)) }
        data.fotoKolongUri?.let { photoItems.add(MonitoringBspsPhotoItem("Kolong", it)) }
        data.fotoPondasiUri?.let { photoItems.add(MonitoringBspsPhotoItem("Pondasi", it)) }
        data.fotoDindingUri?.let { photoItems.add(MonitoringBspsPhotoItem("Dinding", it)) }
        data.fotoLantaiUri?.let { photoItems.add(MonitoringBspsPhotoItem("Lantai", it)) }
        data.fotoAtapUri?.let { photoItems.add(MonitoringBspsPhotoItem("Atap", it)) }
        data.fotoAksesAirBersihUri?.let { photoItems.add(MonitoringBspsPhotoItem("Akses Air Bersih", it)) }
        data.fotoAksesSanitasiUri?.let { photoItems.add(MonitoringBspsPhotoItem("Akses Sanitasi", it)) }

        photosRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        photosRecyclerView.adapter = MonitoringBspsPhotosAdapter(photoItems)
    }

    private fun showDeleteConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Hapus Data Monitoring")
            .setMessage("Apakah Anda yakin ingin menghapus data monitoring ini? Tindakan ini tidak dapat dibatalkan.")
            .setPositiveButton("Hapus") { _, _ ->
                monitoringBspsId?.let { id ->
                    storageManager.deleteMonitoringData(id)
                    Toast.makeText(this, "Data monitoring berhasil dihapus.", Toast.LENGTH_SHORT).show()
                    finish() // Go back to the list
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}

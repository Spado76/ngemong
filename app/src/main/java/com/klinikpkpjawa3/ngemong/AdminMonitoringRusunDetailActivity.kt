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
import androidx.core.widget.NestedScrollView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.klinikpkpjawa3.ngemong.adapters.MonitoringRusunPhotosAdapter
import com.klinikpkpjawa3.ngemong.model.MonitoringRusunData
import com.klinikpkpjawa3.ngemong.utils.MonitoringRusunStorageManager

class AdminMonitoringRusunDetailActivity : AppCompatActivity() {

    private lateinit var storageManager: MonitoringRusunStorageManager
    private var monitoringRusunId: String? = null
    private var currentMonitoringRusunData: MonitoringRusunData? = null

    private lateinit var progressBar: ProgressBar
    private lateinit var contentLayout: NestedScrollView

    // Data Proyek
    private lateinit var namaRusunText: TextView
    private lateinit var jmlLantaiText: TextView
    private lateinit var jmlUnitText: TextView
    private lateinit var jmlTowerText: TextView
    private lateinit var tipeRusunText: TextView
    private lateinit var thnAnggaranText: TextView

    // Lokasi
    private lateinit var alamatText: TextView
    private lateinit var kelurahanText: TextView
    private lateinit var kapanewonText: TextView
    private lateinit var provinsiText: TextView
    private lateinit var kabupatenText: TextView
    private lateinit var latitudeText: TextView
    private lateinit var longitudeText: TextView

    // Penyedia Jasa Kontraktor
    private lateinit var krPenyediaJasaText: TextView
    private lateinit var krNamaPenyediaJasaText: TextView
    private lateinit var krJabatanText: TextView
    private lateinit var krEmailText: TextView
    private lateinit var krNomorHpText: TextView

    // Penyedia Jasa Konsultan
    private lateinit var knPenyediaJasaText: TextView
    private lateinit var knNamaPenyediaJasaText: TextView
    private lateinit var knJabatanText: TextView
    private lateinit var knEmailText: TextView
    private lateinit var knNomorHpText: TextView

    // Data Kontrak Kontraktor
    private lateinit var dkkrPenyediaJasaText: TextView
    private lateinit var dkkrNomorTanggalKontrakText: TextView
    private lateinit var dkkrWaktuPelaksanaanText: TextView
    private lateinit var dkkrNilaiKontrakText: TextView

    // Data Kontrak Konsultan
    private lateinit var dkknPenyediaJasaText: TextView
    private lateinit var dkknNomorTanggalKontrakText: TextView
    private lateinit var dkknWaktuPelaksanaanText: TextView
    private lateinit var dkknNilaiKontrakText: TextView

    // Waktu Pelaksanaan
    private lateinit var waktuPelaksanaanText: TextView
    private lateinit var waktuTerpakaiText: TextView
    private lateinit var sisaWaktuText: TextView

    // Progres Pelaksanaan
    private lateinit var rencanaText: TextView
    private lateinit var realisasiText: TextView
    private lateinit var defiasiText: TextView

    // Permasalahan dan Tindak Lanjut
    private lateinit var permasalahanText: TextView
    private lateinit var tindakLanjutText: TextView

    // Status
    private lateinit var statusIndicator: View
    private lateinit var statusText: TextView

    // Photos
    private lateinit var photosRecyclerView: RecyclerView
    private lateinit var photosAdapter: MonitoringRusunPhotosAdapter

    private lateinit var hapusButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_monitoring_rusun_detail)

        storageManager = MonitoringRusunStorageManager(this)
        monitoringRusunId = intent.getStringExtra("monitoring_rusun_id")

        setupToolbar()
        initViews()
        setupListeners()
        loadData()
    }

    private fun setupToolbar() {
        val backButton: ImageView = findViewById(R.id.backButton)
        val titleText: TextView = findViewById(R.id.titleText)
        titleText.text = "Detail Monitoring Rusun"
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun initViews() {
        progressBar = findViewById(R.id.progressBar)
        contentLayout = findViewById(R.id.contentLayout)

        // Data Proyek
        namaRusunText = findViewById(R.id.namaRusunText)
        jmlLantaiText = findViewById(R.id.jmlLantaiText)
        jmlUnitText = findViewById(R.id.jmlUnitText)
        jmlTowerText = findViewById(R.id.jmlTowerText)
        tipeRusunText = findViewById(R.id.tipeRusunText)
        thnAnggaranText = findViewById(R.id.thnAnggaranText)

        // Lokasi
        alamatText = findViewById(R.id.alamatText)
        kelurahanText = findViewById(R.id.kelurahanText)
        kapanewonText = findViewById(R.id.kapanewonText)
        provinsiText = findViewById(R.id.provinsiText)
        kabupatenText = findViewById(R.id.kabupatenText)
        latitudeText = findViewById(R.id.latitudeText)
        longitudeText = findViewById(R.id.longitudeText)

        // Penyedia Jasa Kontraktor
        krPenyediaJasaText = findViewById(R.id.krPenyediaJasaText)
        krNamaPenyediaJasaText = findViewById(R.id.krNamaPenyediaJasaText)
        krJabatanText = findViewById(R.id.krJabatanText)
        krEmailText = findViewById(R.id.krEmailText)
        krNomorHpText = findViewById(R.id.krNomorHpText)

        // Penyedia Jasa Konsultan
        knPenyediaJasaText = findViewById(R.id.knPenyediaJasaText)
        knNamaPenyediaJasaText = findViewById(R.id.knNamaPenyediaJasaText)
        knJabatanText = findViewById(R.id.knJabatanText)
        knEmailText = findViewById(R.id.knEmailText)
        knNomorHpText = findViewById(R.id.knNomorHpText)

        // Data Kontrak Kontraktor
        dkkrPenyediaJasaText = findViewById(R.id.dkkrPenyediaJasaText)
        dkkrNomorTanggalKontrakText = findViewById(R.id.dkkrNomorTanggalKontrakText)
        dkkrWaktuPelaksanaanText = findViewById(R.id.dkkrWaktuPelaksanaanText)
        dkkrNilaiKontrakText = findViewById(R.id.dkkrNilaiKontrakText)

        // Data Kontrak Konsultan
        dkknPenyediaJasaText = findViewById(R.id.dkknPenyediaJasaText)
        dkknNomorTanggalKontrakText = findViewById(R.id.dkknNomorTanggalKontrakText)
        dkknWaktuPelaksanaanText = findViewById(R.id.dkknWaktuPelaksanaanText)
        dkknNilaiKontrakText = findViewById(R.id.dkknNilaiKontrakText)

        // Waktu Pelaksanaan
        waktuPelaksanaanText = findViewById(R.id.waktuPelaksanaanText)
        waktuTerpakaiText = findViewById(R.id.waktuTerpakaiText)
        sisaWaktuText = findViewById(R.id.sisaWaktuText)

        // Progres Pelaksanaan
        rencanaText = findViewById(R.id.rencanaText)
        realisasiText = findViewById(R.id.realisasiText)
        defiasiText = findViewById(R.id.defiasiText)

        // Permasalahan dan Tindak Lanjut
        permasalahanText = findViewById(R.id.permasalahanText)
        tindakLanjutText = findViewById(R.id.tindakLanjutText)

        // Status
        statusIndicator = findViewById(R.id.statusIndicator)
        statusText = findViewById(R.id.statusText)

        // Photos
        photosRecyclerView = findViewById(R.id.photosRecyclerView)
        photosRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        hapusButton = findViewById(R.id.hapusButton)
    }

    private fun setupListeners() {
        hapusButton.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    private fun loadData() {
        progressBar.visibility = View.VISIBLE
        contentLayout.visibility = View.GONE

        monitoringRusunId?.let { id ->
            currentMonitoringRusunData = storageManager.getMonitoringRusunData(id)
            currentMonitoringRusunData?.let { data ->
                displayData(data)
                progressBar.visibility = View.GONE
                contentLayout.visibility = View.VISIBLE
            } ?: run {
                Toast.makeText(this, "Data tidak ditemukan.", Toast.LENGTH_SHORT).show()
                finish()
            }
        } ?: run {
            Toast.makeText(this, "ID data tidak valid.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun displayData(data: MonitoringRusunData) {
        // Data Proyek
        namaRusunText.text = data.namaRusun
        jmlLantaiText.text = data.jmlLantai.toString()
        jmlUnitText.text = data.jmlUnit.toString()
        jmlTowerText.text = data.jmlTower.toString()
        tipeRusunText.text = data.tipeRusun
        thnAnggaranText.text = data.thnAnggaran.toString()

        // Lokasi
        alamatText.text = data.locationAddress
        kelurahanText.text = data.kelurahan
        kapanewonText.text = data.kapanewon
        provinsiText.text = data.provinsi
        kabupatenText.text = data.kabupaten
        latitudeText.text = data.latitude.toString()
        longitudeText.text = data.longitude.toString()

        // Penyedia Jasa Kontraktor
        krPenyediaJasaText.text = data.krPenyediaJasa
        krNamaPenyediaJasaText.text = data.krNamaPenyediaJasa
        krJabatanText.text = data.krJabatan
        krEmailText.text = data.krEmail
        krNomorHpText.text = data.krNohp

        // Penyedia Jasa Konsultan
        knPenyediaJasaText.text = data.knPenyediaJasa
        knNamaPenyediaJasaText.text = data.knNamaPenyediaJasa
        knJabatanText.text = data.knJabatan
        knEmailText.text = data.knEmail
        knNomorHpText.text = data.knNohp

        // Data Kontrak Kontraktor
        dkkrPenyediaJasaText.text = data.dkkrPenyediaJasa
        dkkrNomorTanggalKontrakText.text = data.dkkrNoTglKontrak
        dkkrWaktuPelaksanaanText.text = data.dkkrWkPelaksanaan
        dkkrNilaiKontrakText.text = data.dkkrNilaiKontrak

        // Data Kontrak Konsultan
        dkknPenyediaJasaText.text = data.dkknPenyediaJasa
        dkknNomorTanggalKontrakText.text = data.dkknNoTglKontrak
        dkknWaktuPelaksanaanText.text = data.dkknWkPelaksanaan
        dkknNilaiKontrakText.text = data.dkknNilaiKontrak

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

        // Status
        statusText.text = data.getProgresStatus()
        statusIndicator.setBackgroundColor(data.getStatusIndicatorColor())
        statusText.setTextColor(data.getStatusTextColor())

        // Photos
        photosAdapter = MonitoringRusunPhotosAdapter(data.photoPaths)
        photosRecyclerView.adapter = photosAdapter
    }

    private fun showDeleteConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Hapus Data")
            .setMessage("Apakah Anda yakin ingin menghapus data monitoring rusun ini?")
            .setPositiveButton("Ya") { _, _ ->
                monitoringRusunId?.let { id ->
                    storageManager.deleteMonitoringRusunData(id)
                    Toast.makeText(this, "Data berhasil dihapus.", Toast.LENGTH_SHORT).show()
                    finish() // Go back to the list
                }
            }
            .setNegativeButton("Tidak", null)
            .show()
    }
}

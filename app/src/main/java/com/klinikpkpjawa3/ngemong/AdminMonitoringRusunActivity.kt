package com.klinikpkpjawa3.ngemong

import android.Manifest
import android.app.DatePickerDialog
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.klinikpkpjawa3.ngemong.model.MonitoringRusunData
import com.klinikpkpjawa3.ngemong.utils.MonitoringRusunStorageManager
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AdminMonitoringRusunActivity : AppCompatActivity() {

    private lateinit var storageManager: MonitoringRusunStorageManager

    // Data Proyek
    private lateinit var namaRusunEditText: TextInputEditText
    private lateinit var jmlLantaiEditText: TextInputEditText
    private lateinit var jmlUnitEditText: TextInputEditText
    private lateinit var jmlTowerEditText: TextInputEditText
    private lateinit var tipeRusunEditText: TextInputEditText
    private lateinit var thnAnggaranEditText: TextInputEditText

    // Lokasi
    private lateinit var latitudeEditText: TextInputEditText
    private lateinit var longitudeEditText: TextInputEditText
    private lateinit var locationAddressEditText: TextInputEditText
    private lateinit var provinsiEditText: TextInputEditText
    private lateinit var kabupatenEditText: TextInputEditText
    private lateinit var kapanewonEditText: TextInputEditText
    private lateinit var kelurahanEditText: TextInputEditText

    // Penyedia Jasa Kontraktor
    private lateinit var krPenyediaJasaEditText: TextInputEditText
    private lateinit var krNamaPenyediaJasaEditText: TextInputEditText
    private lateinit var krJabatanEditText: TextInputEditText
    private lateinit var krEmailEditText: TextInputEditText
    private lateinit var krNohpEditText: TextInputEditText

    // Penyedia Jasa Konsultan
    private lateinit var knPenyediaJasaEditText: TextInputEditText
    private lateinit var knNamaPenyediaJasaEditText: TextInputEditText
    private lateinit var knJabatanEditText: TextInputEditText
    private lateinit var knEmailEditText: TextInputEditText
    private lateinit var knNohpEditText: TextInputEditText

    // Data Kontrak Kontraktor
    private lateinit var dkkrPenyediaJasaEditText: TextInputEditText
    private lateinit var dkkrNoTglKontrakEditText: TextInputEditText
    private lateinit var dkkrWkPelaksanaanEditText: TextInputEditText
    private lateinit var dkkrNilaiKontrakEditText: TextInputEditText

    // Data Kontrak Konsultan
    private lateinit var dkknPenyediaJasaEditText: TextInputEditText
    private lateinit var dkknNoTglKontrakEditText: TextInputEditText
    private lateinit var dkknWkPelaksanaanEditText: TextInputEditText
    private lateinit var dkknNilaiKontrakEditText: TextInputEditText

    // Waktu Pelaksanaan
    private lateinit var waktuPelaksanaanEditText: TextInputEditText
    private lateinit var waktuTerpakaiEditText: TextInputEditText
    private lateinit var sisaWaktuEditText: TextInputEditText

    // Progres Pelaksanaan
    private lateinit var rencanaEditText: TextInputEditText
    private lateinit var realisasiEditText: TextInputEditText
    private lateinit var defiasiEditText: TextInputEditText

    // Permasalahan dan Tindak Lanjut
    private lateinit var permasalahanEditText: TextInputEditText
    private lateinit var tindakLanjutEditText: TextInputEditText

    // Photos
    private lateinit var btnUploadTd: Button
    private lateinit var btnUploadTb: Button
    private lateinit var btnUploadTs: Button
    private lateinit var btnUploadTdalam: Button

    private val photoUris = mutableListOf<String>()
    private var currentPhotoUri: Uri? = null

    private lateinit var cameraLauncher: ActivityResultLauncher<Uri>
    private lateinit var galleryLauncher: ActivityResultLauncher<String>
    private lateinit var requestPermissionLauncher: ActivityResultLauncher<String>

    private var currentPhotoType: String? = null // "TD", "TB", "TS", "TDALAM"

    private lateinit var agreementCheckBox: CheckBox
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_monitoring_rusun)

        storageManager = MonitoringRusunStorageManager(this)

        setupToolbar()
        initViews()
        setupListeners()
        setupPhotoLaunchers()
        setupPermissionLauncher()
    }

    private fun setupToolbar() {
        val backButton: ImageView = findViewById(R.id.backButton)
        val titleText: TextView = findViewById(R.id.titleText)
        titleText.text = "Form Monitoring Rusun"
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun initViews() {
        // Data Proyek
        namaRusunEditText = findViewById(R.id.namaRusunEditText)
        jmlLantaiEditText = findViewById(R.id.jmlLantaiEditText)
        jmlUnitEditText = findViewById(R.id.jmlUnitEditText)
        jmlTowerEditText = findViewById(R.id.jmlTowerEditText)
        tipeRusunEditText = findViewById(R.id.tipeRusunEditText)
        thnAnggaranEditText = findViewById(R.id.thnAnggaranEditText)

        // Lokasi
        latitudeEditText = findViewById(R.id.latitudeEditText)
        longitudeEditText = findViewById(R.id.longitudeEditText)
        locationAddressEditText = findViewById(R.id.locationAddressEditText)
        provinsiEditText = findViewById(R.id.provinsiEditText)
        kabupatenEditText = findViewById(R.id.kabupatenEditText)
        kapanewonEditText = findViewById(R.id.kapanewonEditText)
        kelurahanEditText = findViewById(R.id.kelurahanEditText)

        // Penyedia Jasa Kontraktor
        krPenyediaJasaEditText = findViewById(R.id.penyediaJasaEditText)
        krNamaPenyediaJasaEditText = findViewById(R.id.namaPenyediaJasaEditText)
        krJabatanEditText = findViewById(R.id.jabatanEditText)
        krEmailEditText = findViewById(R.id.emailEditText)
        krNohpEditText = findViewById(R.id.nohpEditText)

        // Penyedia Jasa Konsultan
        knPenyediaJasaEditText = findViewById(R.id.konsultanPenyediaJasaEditText)
        knNamaPenyediaJasaEditText = findViewById(R.id.konsultanNamaPenyediaJasaEditText)
        knJabatanEditText = findViewById(R.id.konsultanJabatanEditText)
        knEmailEditText = findViewById(R.id.KonsultanEmailEditText) // Note: XML ID is KonsultanEmailEditText
        knNohpEditText = findViewById(R.id.konsultanNohpEditText)

        // Data Kontrak Kontraktor
        dkkrPenyediaJasaEditText = findViewById(R.id.dkKontraktorPenyediaJasaEditText)
        dkkrNoTglKontrakEditText = findViewById(R.id.dkKontraktorNoTglKontrakEditText)
        dkkrWkPelaksanaanEditText = findViewById(R.id.dkKontraktorWkPelaksanaanEditText)
        dkkrNilaiKontrakEditText = findViewById(R.id.dkKontraktorNilaiKontrakEditText)

        // Data Kontrak Konsultan
        dkknPenyediaJasaEditText = findViewById(R.id.dkKonsultanPenyediaJasaEditText)
        dkknNoTglKontrakEditText = findViewById(R.id.dkKonsultanNoTglKontrakEditText)
        dkknWkPelaksanaanEditText = findViewById(R.id.dkKonsultanWkPelaksanaanEditText)
        dkknNilaiKontrakEditText = findViewById(R.id.dkKonsultanNilaiKontrakEditText)

        // Waktu Pelaksanaan
        waktuPelaksanaanEditText = findViewById(R.id.waktuPelaksanaanEditText)
        waktuTerpakaiEditText = findViewById(R.id.waktuTerpakaiEditText)
        sisaWaktuEditText = findViewById(R.id.sisaWaktuEditText)

        // Progres Pelaksanaan
        rencanaEditText = findViewById(R.id.rencanaEditText)
        realisasiEditText = findViewById(R.id.realisasiEditText)
        defiasiEditText = findViewById(R.id.defiasiEditText)

        // Permasalahan dan Tindak Lanjut
        permasalahanEditText = findViewById(R.id.permasalahanEditText)
        tindakLanjutEditText = findViewById(R.id.tindakLanjutEditText)

        // Photos
        btnUploadTd = findViewById(R.id.btnUploadTd)
        btnUploadTb = findViewById(R.id.btnUploadTb)
        btnUploadTs = findViewById(R.id.btnUploadTs)
        btnUploadTdalam = findViewById(R.id.btnUploadTdalam)

        agreementCheckBox = findViewById(R.id.agreementCheckBox)
        saveButton = findViewById(R.id.saveButton)
    }

    private fun setupListeners() {
        findViewById<Button>(R.id.getCurrentLocationButton).setOnClickListener {
            Toast.makeText(this, "Fitur 'Dapatkan Lokasi Saat Ini' memerlukan integrasi GPS.", Toast.LENGTH_SHORT).show()
            // For a real app, you'd implement location services here.
            // Example: latitudeEditText.setText("...") and longitudeEditText.setText("...")
        }

        findViewById<Button>(R.id.selectLocationButton).setOnClickListener {
            Toast.makeText(this, "Fitur 'Pilih di Peta' memerlukan integrasi Google Maps API.", Toast.LENGTH_SHORT).show()
            // For a real app, you'd launch a map activity here.
        }

        waktuPelaksanaanEditText.setOnClickListener {
            showDatePickerDialog(waktuPelaksanaanEditText)
        }
        waktuTerpakaiEditText.setOnClickListener {
            showDatePickerDialog(waktuTerpakaiEditText)
        }

        waktuPelaksanaanEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateSisaWaktu()
            }
        })

        waktuTerpakaiEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateSisaWaktu()
            }
        })

        rencanaEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateDefiasi()
            }
        })

        realisasiEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateDefiasi()
            }
        })

        btnUploadTd.setOnClickListener { currentPhotoType = "TD"; showImageSourceDialog() }
        btnUploadTb.setOnClickListener { currentPhotoType = "TB"; showImageSourceDialog() }
        btnUploadTs.setOnClickListener { currentPhotoType = "TS"; showImageSourceDialog() }
        btnUploadTdalam.setOnClickListener { currentPhotoType = "TDALAM"; showImageSourceDialog() }

        saveButton.setOnClickListener {
            saveMonitoringRusunData()
        }
    }

    private fun showDatePickerDialog(editText: TextInputEditText) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val selectedDate = Calendar.getInstance()
            selectedDate.set(selectedYear, selectedMonth, selectedDay)
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            editText.setText(dateFormat.format(selectedDate.time))
            // For simplicity, we'll just use the number of days between selected date and today
            // In a real app, you'd calculate actual working days or use a fixed number.
            val diff = (System.currentTimeMillis() - selectedDate.timeInMillis) / (1000 * 60 * 60 * 24)
            if (editText.id == R.id.waktuPelaksanaanEditText) {
                waktuPelaksanaanEditText.setText(diff.toString())
            } else if (editText.id == R.id.waktuTerpakaiEditText) {
                waktuTerpakaiEditText.setText(diff.toString())
            }
        }, year, month, day)
        datePickerDialog.show()
    }

    private fun calculateSisaWaktu() {
        val waktuPelaksanaan = waktuPelaksanaanEditText.text.toString().toIntOrNull() ?: 0
        val waktuTerpakai = waktuTerpakaiEditText.text.toString().toIntOrNull() ?: 0
        sisaWaktuEditText.setText((waktuPelaksanaan - waktuTerpakai).toString())
    }

    private fun calculateDefiasi() {
        val rencana = rencanaEditText.text.toString().toIntOrNull() ?: 0
        val realisasi = realisasiEditText.text.toString().toIntOrNull() ?: 0
        defiasiEditText.setText((realisasi - rencana).toString())
    }

    private fun showImageSourceDialog() {
        val options = arrayOf("Ambil Foto", "Pilih dari Galeri")
        AlertDialog.Builder(this)
            .setTitle("Pilih Sumber Gambar")
            .setItems(options) { dialog, which ->
                when (which) {
                    0 -> checkCameraPermissionAndOpenCamera()
                    1 -> checkStoragePermissionAndOpenGallery()
                }
            }
            .show()
    }

    private fun setupPhotoLaunchers() {
        cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                currentPhotoUri?.let { uri ->
                    addPhotoUri(uri.toString())
                }
            } else {
                Toast.makeText(this, "Gagal mengambil foto", Toast.LENGTH_SHORT).show()
            }
        }

        galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                addPhotoUri(it.toString())
            } ?: Toast.makeText(this, "Tidak ada gambar yang dipilih", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupPermissionLauncher() {
        requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                when (currentPhotoType) {
                    "TD", "TB", "TS", "TDALAM" -> openCamera()
                    else -> openGallery()
                }
            } else {
                Toast.makeText(this, "Izin diperlukan untuk mengakses kamera/galeri.", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun checkCameraPermissionAndOpenCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            openCamera()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun checkStoragePermissionAndOpenGallery() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
            openGallery()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    private fun openCamera() {
        val photoFile = createImageFile()
        currentPhotoUri = FileProvider.getUriForFile(this, "${packageName}.provider", photoFile)
        currentPhotoUri?.let { uri ->
            cameraLauncher.launch(uri)
        } ?: Toast.makeText(this, "Gagal membuat URI untuk kamera", Toast.LENGTH_SHORT).show()
    }

    private fun createImageFile(): java.io.File? {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(java.util.Date())
        val storageDir: java.io.File? = getExternalFilesDir(android.os.Environment.DIRECTORY_PICTURES)
        return java.io.File.createTempFile(
            "JPEG_${timeStamp}_",
            ".jpg",
            storageDir
        )
    }

    private fun openGallery() {
        galleryLauncher.launch("image/*")
    }

    private fun addPhotoUri(uriString: String) {
        photoUris.add(uriString)
        when (currentPhotoType) {
            "TD" -> "Foto Tampak Depan: ${uriString.substringAfterLast('/')}"
            "TB" -> "Foto Tampak Belakang: ${uriString.substringAfterLast('/')}"
            "TS" -> "Foto Tampak Samping: ${uriString.substringAfterLast('/')}"
            "TDALAM" -> "Foto Tampak Dalam: ${uriString.substringAfterLast('/')}"
        }
        Toast.makeText(this, "Foto berhasil diunggah", Toast.LENGTH_SHORT).show()
    }

    private fun saveMonitoringRusunData() {
        // Validate inputs
        if (!validateInputs()) {
            Toast.makeText(this, "Harap lengkapi semua data yang diperlukan.", Toast.LENGTH_LONG).show()
            return
        }
        if (!agreementCheckBox.isChecked) {
            Toast.makeText(this, "Anda harus menyetujui pernyataan di atas.", Toast.LENGTH_LONG).show()
            return
        }

        val data = MonitoringRusunData(
            namaRusun = namaRusunEditText.text.toString(),
            jmlLantai = jmlLantaiEditText.text.toString().toInt(),
            jmlUnit = jmlUnitEditText.text.toString().toInt(),
            jmlTower = jmlTowerEditText.text.toString().toInt(),
            tipeRusun = tipeRusunEditText.text.toString(),
            thnAnggaran = thnAnggaranEditText.text.toString().toInt(),
            latitude = latitudeEditText.text.toString().toDoubleOrNull() ?: 0.0,
            longitude = longitudeEditText.text.toString().toDoubleOrNull() ?: 0.0,
            locationAddress = locationAddressEditText.text.toString(),
            provinsi = provinsiEditText.text.toString(),
            kabupaten = kabupatenEditText.text.toString(),
            kapanewon = kapanewonEditText.text.toString(),
            kelurahan = kelurahanEditText.text.toString(),
            krPenyediaJasa = krPenyediaJasaEditText.text.toString(),
            krNamaPenyediaJasa = krNamaPenyediaJasaEditText.text.toString(),
            krJabatan = krJabatanEditText.text.toString(),
            krEmail = krEmailEditText.text.toString(),
            krNohp = krNohpEditText.text.toString(),
            knPenyediaJasa = knPenyediaJasaEditText.text.toString(),
            knNamaPenyediaJasa = knNamaPenyediaJasaEditText.text.toString(),
            knJabatan = knJabatanEditText.text.toString(),
            knEmail = knEmailEditText.text.toString(),
            knNohp = knNohpEditText.text.toString(),
            dkkrPenyediaJasa = dkkrPenyediaJasaEditText.text.toString(),
            dkkrNoTglKontrak = dkkrNoTglKontrakEditText.text.toString(),
            dkkrWkPelaksanaan = dkkrWkPelaksanaanEditText.text.toString(),
            dkkrNilaiKontrak = dkkrNilaiKontrakEditText.text.toString(),
            dkknPenyediaJasa = dkknPenyediaJasaEditText.text.toString(),
            dkknNoTglKontrak = dkknNoTglKontrakEditText.text.toString(),
            dkknWkPelaksanaan = dkknWkPelaksanaanEditText.text.toString(),
            dkknNilaiKontrak = dkknNilaiKontrakEditText.text.toString(),
            waktuPelaksanaan = waktuPelaksanaanEditText.text.toString().toInt(),
            waktuTerpakai = waktuTerpakaiEditText.text.toString().toInt(),
            rencana = rencanaEditText.text.toString().toInt(),
            realisasi = realisasiEditText.text.toString().toInt(),
            permasalahan = permasalahanEditText.text.toString(),
            tindakLanjut = tindakLanjutEditText.text.toString(),
            photoPaths = photoUris.toList()
        )

        storageManager.saveMonitoringRusunData(data)
        Toast.makeText(this, "Data monitoring rusun berhasil disimpan!", Toast.LENGTH_SHORT).show()
        finish() // Go back to the list activity
    }

    private fun validateInputs(): Boolean {
        var isValid = true

        val textInputLayouts = listOf(
            findViewById<TextInputLayout>(R.id.namaRusunInputLayout),
            findViewById<TextInputLayout>(R.id.jmlLantaiInputLayout),
            findViewById<TextInputLayout>(R.id.jmlUnitInputLayout),
            findViewById<TextInputLayout>(R.id.jmlTowerInputLayout),
            findViewById<TextInputLayout>(R.id.tipeRusunInputLayout),
            findViewById<TextInputLayout>(R.id.thnAnggaranInputLayout),
            findViewById<TextInputLayout>(R.id.latitudeInputLayout),
            findViewById<TextInputLayout>(R.id.longitudeInputLayout),
            findViewById<TextInputLayout>(R.id.locationAddressInputLayout),
            findViewById<TextInputLayout>(R.id.provinsiInputLayout),
            findViewById<TextInputLayout>(R.id.kabupatenInputLayout),
            findViewById<TextInputLayout>(R.id.kapanewonInputLayout),
            findViewById<TextInputLayout>(R.id.kelurahanInputLayout),
            findViewById<TextInputLayout>(R.id.penyediaJasaInputLayout),
            findViewById<TextInputLayout>(R.id.namaPenyediaJasaInputLayout),
            findViewById<TextInputLayout>(R.id.jabatanInputLayout),
            findViewById<TextInputLayout>(R.id.emailInputLayout),
            findViewById<TextInputLayout>(R.id.nohpInputLayout),
            findViewById<TextInputLayout>(R.id.konsultanPenyediaJasaInputLayout),
            findViewById<TextInputLayout>(R.id.konsultanNamaPenyediaJasaInputLayout),
            findViewById<TextInputLayout>(R.id.konsultanJabatanInputLayout),
            findViewById<TextInputLayout>(R.id.konsultanEmailInputLayout),
            findViewById<TextInputLayout>(R.id.konsultanNohpInputLayout),
            findViewById<TextInputLayout>(R.id.dkKontraktorPenyediaJasaInputLayout),
            findViewById<TextInputLayout>(R.id.dkKontraktorNoTglKontrakInputLayout),
            findViewById<TextInputLayout>(R.id.dkKontraktorWkPelaksanaanInputLayout),
            findViewById<TextInputLayout>(R.id.dkKontraktorNilaiKontrakInputLayout),
            findViewById<TextInputLayout>(R.id.dkKonsultanPenyediaJasaInputLayout),
            findViewById<TextInputLayout>(R.id.dkKonsultanNoTglKontrakInputLayout),
            findViewById<TextInputLayout>(R.id.dkKonsultanWkPelaksanaanInputLayout),
            findViewById<TextInputLayout>(R.id.dkKonsultanNilaiKontrakInputLayout),
            findViewById<TextInputLayout>(R.id.waktuPelaksanaanInputLayout),
            findViewById<TextInputLayout>(R.id.waktuTerpakaiInputLayout),
            findViewById<TextInputLayout>(R.id.rencanaInputLayout),
            findViewById<TextInputLayout>(R.id.realisasiInputLayout),
            findViewById<TextInputLayout>(R.id.permasalahanInputLayout),
            findViewById<TextInputLayout>(R.id.tindakLanjutInputLayout)
        )

        for (layout in textInputLayouts) {
            val editText = layout.editText
            if (editText != null && editText.text.isNullOrBlank()) {
                layout.error = "Bidang ini tidak boleh kosong"
                isValid = false
            } else {
                layout.error = null
            }
        }

        // Specific validation for percentage fields
        val percentageFields = listOf(rencanaEditText, realisasiEditText)
        for (field in percentageFields) {
            val value = field.text.toString().toIntOrNull()
            if (value == null || value < 0 || value > 100) {
                findViewById<TextInputLayout>(field.id.let {
                    when (it) {
                        R.id.rencanaEditText -> R.id.rencanaInputLayout
                        R.id.realisasiEditText -> R.id.realisasiInputLayout
                        else -> 0 // Should not happen
                    }
                }).error = "Harus angka antara 0-100"
                isValid = false
            }
        }

        if (photoUris.isEmpty()) {
            Toast.makeText(this, "Harap unggah setidaknya satu foto dokumentasi.", Toast.LENGTH_LONG).show()
            isValid = false
        }

        return isValid
    }
}

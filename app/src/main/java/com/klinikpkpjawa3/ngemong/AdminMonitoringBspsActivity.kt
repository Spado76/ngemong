package com.klinikpkpjawa3.ngemong

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.klinikpkpjawa3.ngemong.model.MonitoringBspsData
import com.klinikpkpjawa3.ngemong.utils.MonitoringBspsStorageManager
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.UUID

class AdminMonitoringBspsActivity : AppCompatActivity() {

    private lateinit var storageManager: MonitoringBspsStorageManager

    // Data Pribadi
    private lateinit var nameEditText: TextInputEditText
    private lateinit var nikEditText: TextInputEditText
    private lateinit var noBnpaEditText: TextInputEditText
    private lateinit var genderRadioGroup: RadioGroup
    private lateinit var maleRadioButton: RadioButton
    private lateinit var femaleRadioButton: RadioButton
    private lateinit var nokkEditText: TextInputEditText
    private lateinit var phoneEditText: TextInputEditText
    private lateinit var tahapEditText: TextInputEditText
    private lateinit var pendapatanEditText: TextInputEditText
    private lateinit var pekerjaanEditText: TextInputEditText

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

    // Lokasi
    private lateinit var latitudeEditText: TextInputEditText
    private lateinit var longitudeEditText: TextInputEditText
    private lateinit var locationAddressEditText: TextInputEditText
    private lateinit var kapanewonEditText: TextInputEditText
    private lateinit var kelurahanEditText: TextInputEditText
    private lateinit var padukuhanEditText: TextInputEditText
    private lateinit var getCurrentLocationButton: Button
    private lateinit var selectLocationButton: Button

    // Upload Foto
    private lateinit var btnUploadRa: Button
    private lateinit var btnUploadKl: Button
    private lateinit var btnUploadPon: Button
    private lateinit var btnUploadDi: Button
    private lateinit var btnUploadLa: Button
    private lateinit var btnUploadAt: Button
    private lateinit var btnUploadAir: Button
    private lateinit var btnUploadSan: Button

    private var fotoRangkaAtapUri: Uri? = null
    private var fotoKolongUri: Uri? = null
    private var fotoPondasiUri: Uri? = null
    private var fotoDindingUri: Uri? = null
    private var fotoLantaiUri: Uri? = null
    private var fotoAtapUri: Uri? = null
    private var fotoAksesAirBersihUri: Uri? = null
    private var fotoAksesSanitasiUri: Uri? = null

    // Persetujuan
    private lateinit var agreementCheckBox: CheckBox
    private lateinit var namaTfl1EditText: TextInputEditText
    private lateinit var namaTfl2EditText: TextInputEditText
    private lateinit var saveButton: Button

    // Activity Result Launchers for Camera/Gallery
    private val requestCameraPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
        if (isGranted) {
            openCamera()
        } else {
            Toast.makeText(this, "Izin kamera diperlukan untuk mengambil foto.", Toast.LENGTH_SHORT).show()
        }
    }

    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            currentPhotoUri?.let { uri ->
                when (currentPhotoTarget) {
                    "RA" -> fotoRangkaAtapUri = uri
                    "KL" -> fotoKolongUri = uri
                    "PON" -> fotoPondasiUri = uri
                    "DI" -> fotoDindingUri = uri
                    "LA" -> fotoLantaiUri = uri
                    "AT" -> fotoAtapUri = uri
                    "AIR" -> fotoAksesAirBersihUri = uri
                    "SAN" -> fotoAksesSanitasiUri = uri
                }
                Toast.makeText(this, "Foto berhasil diunggah!", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Pengambilan foto dibatalkan.", Toast.LENGTH_SHORT).show()
        }
    }

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            when (currentPhotoTarget) {
                "RA" -> fotoRangkaAtapUri = it
                "KL" -> fotoKolongUri = it
                "PON" -> fotoPondasiUri = it
                "DI" -> fotoDindingUri = it
                "LA" -> fotoLantaiUri = it
                "AT" -> fotoAtapUri = it
                "AIR" -> fotoAksesAirBersihUri = it
                "SAN" -> fotoAksesSanitasiUri = it
            }
            Toast.makeText(this, "Foto berhasil diunggah!", Toast.LENGTH_SHORT).show()
        } ?: Toast.makeText(this, "Pemilihan foto dibatalkan.", Toast.LENGTH_SHORT).show()
    }

    private var currentPhotoUri: Uri? = null
    private var currentPhotoTarget: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_monitoring_bsps)

        val backButton = findViewById<ImageView>(R.id.backButton)
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        storageManager = MonitoringBspsStorageManager(this)

        // Initialize views
        nameEditText = findViewById(R.id.nameEditText)
        nikEditText = findViewById(R.id.nikEditText)
        noBnpaEditText = findViewById(R.id.noBnpaEditText)
        genderRadioGroup = findViewById(R.id.genderRadioGroup)
        maleRadioButton = findViewById(R.id.maleRadioButton)
        femaleRadioButton = findViewById(R.id.femaleRadioButton)
        nokkEditText = findViewById(R.id.nokkEditText)
        phoneEditText = findViewById(R.id.phoneEditText)
        tahapEditText = findViewById(R.id.tahapEditText)
        pendapatanEditText = findViewById(R.id.pendapatanEditText)
        pekerjaanEditText = findViewById(R.id.perkejaanEditText) // Note: XML has 'perkejaanEditText'

        waktuPelaksanaanEditText = findViewById(R.id.waktuPelaksanaanEditText)
        waktuTerpakaiEditText = findViewById(R.id.waktuTerpakaiEditText)
        sisaWaktuEditText = findViewById(R.id.sisaWaktuEditText)

        rencanaEditText = findViewById(R.id.rencanaEditText)
        realisasiEditText = findViewById(R.id.realisasiEditText)
        defiasiEditText = findViewById(R.id.defiasiEditText)

        permasalahanEditText = findViewById(R.id.permasalahanEditText)
        tindakLanjutEditText = findViewById(R.id.tindakLanjutEditText)

        latitudeEditText = findViewById(R.id.latitudeEditText)
        longitudeEditText = findViewById(R.id.longitudeEditText)
        locationAddressEditText = findViewById(R.id.locationAddressEditText)
        kapanewonEditText = findViewById(R.id.kapanewonEditText)
        kelurahanEditText = findViewById(R.id.kelurahanEditText)
        padukuhanEditText = findViewById(R.id.padukuhanEditText)
        getCurrentLocationButton = findViewById(R.id.getCurrentLocationButton)
        selectLocationButton = findViewById(R.id.selectLocationButton)

        btnUploadRa = findViewById(R.id.btnUploadRa)
        btnUploadKl = findViewById(R.id.btnUploadKl)
        btnUploadPon = findViewById(R.id.btnUploadPon)
        btnUploadDi = findViewById(R.id.btnUploadDi)
        btnUploadLa = findViewById(R.id.btnUploadLa)
        btnUploadAt = findViewById(R.id.btnUploadAt)
        btnUploadAir = findViewById(R.id.btnUploadAir)
        btnUploadSan = findViewById(R.id.btnUploadSan)

        agreementCheckBox = findViewById(R.id.agreementCheckBox)
        namaTfl1EditText = findViewById(R.id.namaTfl1EditText)
        namaTfl2EditText = findViewById(R.id.namaTfl2EditText)
        saveButton = findViewById(R.id.saveButton)

        // Set up auto-calculation for Sisa Waktu
        val timeTextWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateSisaWaktu()
            }
        }
        waktuPelaksanaanEditText.addTextChangedListener(timeTextWatcher)
        waktuTerpakaiEditText.addTextChangedListener(timeTextWatcher)
        sisaWaktuEditText.isEnabled = false // Make Sisa Waktu non-editable

        // Set up auto-calculation for Defiasi
        val progressTextWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateDefiasi()
            }
        }
        rencanaEditText.addTextChangedListener(progressTextWatcher)
        realisasiEditText.addTextChangedListener(progressTextWatcher)
        defiasiEditText.isEnabled = false // Make Defiasi non-editable

        // Set up image upload buttons
        btnUploadRa.setOnClickListener { showImageSourceDialog("RA") }
        btnUploadKl.setOnClickListener { showImageSourceDialog("KL") }
        btnUploadPon.setOnClickListener { showImageSourceDialog("PON") }
        btnUploadDi.setOnClickListener { showImageSourceDialog("DI") }
        btnUploadLa.setOnClickListener { showImageSourceDialog("LA") }
        btnUploadAt.setOnClickListener { showImageSourceDialog("AT") }
        btnUploadAir.setOnClickListener { showImageSourceDialog("AIR") }
        btnUploadSan.setOnClickListener { showImageSourceDialog("SAN") }

        // Location buttons (simplified for local storage)
        getCurrentLocationButton.setOnClickListener {
            Toast.makeText(this, "Fitur lokasi saat ini belum diimplementasikan untuk monitoring lokal.", Toast.LENGTH_SHORT).show()
            // In a real app, you'd use FusedLocationProviderClient here
        }
        selectLocationButton.setOnClickListener {
            Toast.makeText(this, "Fitur pilih di peta belum diimplementasikan untuk monitoring lokal.", Toast.LENGTH_SHORT).show()
            // In a real app, you'd launch LocationPickerActivity
        }

        saveButton.setOnClickListener {
            saveMonitoringData()
        }
    }

    private fun calculateSisaWaktu() {
        val waktuPelaksanaan = waktuPelaksanaanEditText.text.toString().toIntOrNull() ?: 0
        val waktuTerpakai = waktuTerpakaiEditText.text.toString().toIntOrNull() ?: 0
        val sisaWaktu = waktuPelaksanaan - waktuTerpakai
        sisaWaktuEditText.setText(sisaWaktu.toString())
    }

    private fun calculateDefiasi() {
        val rencana = rencanaEditText.text.toString().toIntOrNull() ?: 0
        val realisasi = realisasiEditText.text.toString().toIntOrNull() ?: 0
        val defiasi = rencana - realisasi
        defiasiEditText.setText(defiasi.toString())
    }

    private fun showImageSourceDialog(target: String) {
        currentPhotoTarget = target
        val options = arrayOf("Ambil Foto", "Pilih dari Galeri")
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Pilih Sumber Gambar")
        builder.setItems(options) { dialog, which ->
            when (which) {
                0 -> { // Ambil Foto
                    if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                        openCamera()
                    } else {
                        requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                }
                1 -> { // Pilih dari Galeri
                    pickImageLauncher.launch("image/*")
                }
            }
        }
        builder.show()
    }

    private fun openCamera() {
        val photoFile = createImageFile()
        currentPhotoUri = photoFile?.let {
            androidx.core.content.FileProvider.getUriForFile(
                this,
                "${applicationContext.packageName}.provider",
                it
            )
        }
        currentPhotoUri?.let { takePictureLauncher.launch(it) }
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

    private fun saveMonitoringData() {
        // Validate inputs
        val namaLengkap = nameEditText.text.toString().trim()
        val nik = nikEditText.text.toString().trim()
        val noBnpa = noBnpaEditText.text.toString().trim()
        val jenisKelaminId = genderRadioGroup.checkedRadioButtonId
        val jenisKelamin = if (jenisKelaminId != -1) {
            if (jenisKelaminId == maleRadioButton.id) "Laki-laki" else "Perempuan"
        } else ""
        val noKk = nokkEditText.text.toString().trim()
        val noTelepon = phoneEditText.text.toString().trim()
        val tahap = tahapEditText.text.toString().trim()
        val pendapatan = pendapatanEditText.text.toString().trim()
        val pekerjaan = pekerjaanEditText.text.toString().trim()

        val waktuPelaksanaan = waktuPelaksanaanEditText.text.toString().toIntOrNull() ?: 0
        val waktuTerpakai = waktuTerpakaiEditText.text.toString().toIntOrNull() ?: 0
        val sisaWaktu = sisaWaktuEditText.text.toString().toIntOrNull() ?: 0

        val rencana = rencanaEditText.text.toString().toIntOrNull() ?: 0
        val realisasi = realisasiEditText.text.toString().toIntOrNull() ?: 0
        val defiasi = defiasiEditText.text.toString().toIntOrNull() ?: 0

        val permasalahan = permasalahanEditText.text.toString().trim()
        val tindakLanjut = tindakLanjutEditText.text.toString().trim()

        val latitude = latitudeEditText.text.toString().toDoubleOrNull() ?: 0.0
        val longitude = longitudeEditText.text.toString().toDoubleOrNull() ?: 0.0
        val alamatLokasi = locationAddressEditText.text.toString().trim()
        val kapanewon = kapanewonEditText.text.toString().trim()
        val kelurahan = kelurahanEditText.text.toString().trim()
        val padukuhan = padukuhanEditText.text.toString().trim()

        val agreementChecked = agreementCheckBox.isChecked
        val namaTfl1 = namaTfl1EditText.text.toString().trim()
        val namaTfl2 = namaTfl2EditText.text.toString().trim()

        // Basic validation
        if (namaLengkap.isEmpty() || nik.isEmpty() || noBnpa.isEmpty() || jenisKelamin.isEmpty() ||
            noKk.isEmpty() || noTelepon.isEmpty() || tahap.isEmpty() || pendapatan.isEmpty() ||
            pekerjaan.isEmpty() || permasalahan.isEmpty() || tindakLanjut.isEmpty() ||
            alamatLokasi.isEmpty() || kapanewon.isEmpty() || kelurahan.isEmpty() || padukuhan.isEmpty() ||
            !agreementChecked || namaTfl1.isEmpty() || namaTfl2.isEmpty()
        ) {
            Toast.makeText(this, "Harap lengkapi semua data dan setujui pernyataan.", Toast.LENGTH_LONG).show()
            return
        }

        if (nik.length != 16 || !nik.all { it.isDigit() }) {
            findViewById<TextInputLayout>(R.id.nikInputLayout).error = "NIK harus 16 digit angka"
            return
        } else {
            findViewById<TextInputLayout>(R.id.nikInputLayout).error = null
        }

        if (noKk.length != 16 || !noKk.all { it.isDigit() }) {
            findViewById<TextInputLayout>(R.id.nokkInputLayout).error = "Nomor KK harus 16 digit angka"
            return
        } else {
            findViewById<TextInputLayout>(R.id.nokkInputLayout).error = null
        }

        val newMonitoringData = MonitoringBspsData(
            id = UUID.randomUUID().toString(), // Generate unique ID
            namaLengkap = namaLengkap,
            nik = nik,
            noBnpa = noBnpa,
            jenisKelamin = jenisKelamin,
            noKk = noKk,
            noTelepon = noTelepon,
            tahap = tahap,
            pendapatan = pendapatan,
            pekerjaan = pekerjaan,
            waktuPelaksanaan = waktuPelaksanaan,
            waktuTerpakai = waktuTerpakai,
            sisaWaktu = sisaWaktu,
            rencana = rencana,
            realisasi = realisasi,
            defiasi = defiasi,
            permasalahan = permasalahan,
            tindakLanjut = tindakLanjut,
            latitude = latitude,
            longitude = longitude,
            alamatLokasi = alamatLokasi,
            kapanewon = kapanewon,
            kelurahan = kelurahan,
            padukuhan = padukuhan,
            fotoRangkaAtapUri = fotoRangkaAtapUri?.toString(),
            fotoKolongUri = fotoKolongUri?.toString(),
            fotoPondasiUri = fotoPondasiUri?.toString(),
            fotoDindingUri = fotoDindingUri?.toString(),
            fotoLantaiUri = fotoLantaiUri?.toString(),
            fotoAtapUri = fotoAtapUri?.toString(),
            fotoAksesAirBersihUri = fotoAksesAirBersihUri?.toString(),
            fotoAksesSanitasiUri = fotoAksesSanitasiUri?.toString(),
            agreementChecked = agreementChecked,
            namaTfl1 = namaTfl1,
            namaTfl2 = namaTfl2
        )

        storageManager.saveMonitoringData(newMonitoringData)
        Toast.makeText(this, "Data monitoring BSPS berhasil disimpan!", Toast.LENGTH_SHORT).show()
        setResult(Activity.RESULT_OK)
        finish()
    }
}

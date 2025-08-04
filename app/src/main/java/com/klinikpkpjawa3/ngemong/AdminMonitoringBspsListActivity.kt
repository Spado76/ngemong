package com.klinikpkpjawa3.ngemong

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.klinikpkpjawa3.ngemong.adapters.MonitoringBspsAdapter
import com.klinikpkpjawa3.ngemong.utils.MonitoringBspsStorageManager

class AdminMonitoringBspsListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var emptyStateText: TextView
    private lateinit var buttonBuatPendaftaranBaru: MaterialButton
    private lateinit var storageManager: MonitoringBspsStorageManager
    private lateinit var adapter: MonitoringBspsAdapter

    private val formResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            loadMonitoringData()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_monitoring_bsps_list)

        val toolbarBackButton: ImageView = findViewById(R.id.backButton)
        toolbarBackButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        recyclerView = findViewById(R.id.recyclerViewMonitoringBsps)
        progressBar = findViewById(R.id.progressBar)
        emptyStateText = findViewById(R.id.emptyStateText)
        buttonBuatPendaftaranBaru = findViewById(R.id.buttonBuatPendaftaranBaru)

        storageManager = MonitoringBspsStorageManager(this)

        setupRecyclerView()

        buttonBuatPendaftaranBaru.setOnClickListener {
            val intent = Intent(this, AdminMonitoringBspsActivity::class.java)
            formResultLauncher.launch(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadMonitoringData()
    }

    private fun setupRecyclerView() {
        adapter = MonitoringBspsAdapter(emptyList()) { data ->
            val intent = Intent(this, AdminMonitoringBspsDetailActivity::class.java).apply {
                putExtra("monitoring_bsps_id", data.id)
            }
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun loadMonitoringData() {
        progressBar.visibility = View.VISIBLE
        emptyStateText.visibility = View.GONE
        recyclerView.visibility = View.GONE

        val dataList = storageManager.getMonitoringList()

        progressBar.visibility = View.GONE
        if (dataList.isEmpty()) {
            emptyStateText.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyStateText.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            adapter.updateData(dataList)
        }
    }
}

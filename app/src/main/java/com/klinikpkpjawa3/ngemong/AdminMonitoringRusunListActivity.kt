package com.klinikpkpjawa3.ngemong

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.klinikpkpjawa3.ngemong.adapters.MonitoringRusunAdapter
import com.klinikpkpjawa3.ngemong.utils.MonitoringRusunStorageManager

class AdminMonitoringRusunListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MonitoringRusunAdapter
    private lateinit var storageManager: MonitoringRusunStorageManager
    private lateinit var progressBar: ProgressBar
    private lateinit var emptyStateText: TextView
    private lateinit var buttonBuatPendaftaranBaru: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_monitoring_rusun_list)

        storageManager = MonitoringRusunStorageManager(this)

        setupToolbar()
        initViews()
        setupRecyclerView()
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        loadMonitoringRusunData()
    }

    private fun setupToolbar() {
        val backButton: ImageView = findViewById(R.id.backButton)
        val titleText: TextView = findViewById(R.id.titleText)
        titleText.text = "Monitoring Rusun"
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewMonitoringRusun)
        progressBar = findViewById(R.id.progressBar)
        emptyStateText = findViewById(R.id.emptyStateText)
        buttonBuatPendaftaranBaru = findViewById(R.id.buttonBuatPendaftaranBaru)
    }

    private fun setupRecyclerView() {
        adapter = MonitoringRusunAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        buttonBuatPendaftaranBaru.setOnClickListener {
            startActivity(Intent(this, AdminMonitoringRusunActivity::class.java))
        }
    }

    private fun loadMonitoringRusunData() {
        progressBar.visibility = View.VISIBLE
        emptyStateText.visibility = View.GONE
        recyclerView.visibility = View.GONE

        val dataList = storageManager.getMonitoringRusunDataList()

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

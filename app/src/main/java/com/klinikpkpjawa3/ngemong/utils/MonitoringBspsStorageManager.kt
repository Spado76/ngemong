package com.klinikpkpjawa3.ngemong.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.klinikpkpjawa3.ngemong.model.MonitoringBspsData

class MonitoringBspsStorageManager(context: Context) {

    private val prefs = context.getSharedPreferences("monitoring_bsps_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val KEY_MONITORING_LIST = "monitoring_bsps_list"
    }

    fun saveMonitoringData(data: MonitoringBspsData) {
        val currentList = getMonitoringList().toMutableList()
        // Check if data with this ID already exists (for updates, though not explicitly requested for update, good practice)
        val existingIndex = currentList.indexOfFirst { it.id == data.id }
        if (existingIndex != -1) {
            currentList[existingIndex] = data
        } else {
            currentList.add(data)
        }
        val json = gson.toJson(currentList)
        prefs.edit().putString(KEY_MONITORING_LIST, json).apply()
    }

    fun getMonitoringList(): List<MonitoringBspsData> {
        val json = prefs.getString(KEY_MONITORING_LIST, null)
        return if (json != null) {
            val type = object : TypeToken<List<MonitoringBspsData>>() {}.type
            gson.fromJson(json, type)
        } else {
            emptyList()
        }
    }

    fun getMonitoringDataById(id: String): MonitoringBspsData? {
        return getMonitoringList().find { it.id == id }
    }

    fun deleteMonitoringData(id: String) {
        val currentList = getMonitoringList().toMutableList()
        val updatedList = currentList.filter { it.id != id }
        val json = gson.toJson(updatedList)
        prefs.edit().putString(KEY_MONITORING_LIST, json).apply()
    }

    fun clearAllMonitoringData() {
        prefs.edit().remove(KEY_MONITORING_LIST).apply()
    }
}

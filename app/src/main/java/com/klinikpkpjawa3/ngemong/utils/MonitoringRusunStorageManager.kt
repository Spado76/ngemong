package com.klinikpkpjawa3.ngemong.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.klinikpkpjawa3.ngemong.model.MonitoringRusunData

class MonitoringRusunStorageManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val PREF_NAME = "monitoring_rusun_prefs"
        private const val KEY_MONITORING_DATA = "monitoring_rusun_data"
    }

    fun saveMonitoringRusunData(data: MonitoringRusunData) {
        val currentList = getMonitoringRusunDataList().toMutableList()
        val existingIndex = currentList.indexOfFirst { it.id == data.id }

        if (existingIndex != -1) {
            // Update existing entry
            currentList[existingIndex] = data
        } else {
            // Add new entry
            currentList.add(data)
        }
        // Sort by creation date, newest first
        currentList.sortByDescending { it.createdAt }
        val json = gson.toJson(currentList)
        sharedPreferences.edit().putString(KEY_MONITORING_DATA, json).apply()
    }

    fun getMonitoringRusunDataList(): List<MonitoringRusunData> {
        val json = sharedPreferences.getString(KEY_MONITORING_DATA, null)
        return if (json != null) {
            val type = object : TypeToken<List<MonitoringRusunData>>() {}.type
            gson.fromJson(json, type)
        } else {
            emptyList()
        }
    }

    fun getMonitoringRusunData(id: String): MonitoringRusunData? {
        return getMonitoringRusunDataList().find { it.id == id }
    }

    fun deleteMonitoringRusunData(id: String) {
        val currentList = getMonitoringRusunDataList().toMutableList()
        val removed = currentList.removeIf { it.id == id }
        if (removed) {
            val json = gson.toJson(currentList)
            sharedPreferences.edit().putString(KEY_MONITORING_DATA, json).apply()
        }
    }

    fun clearAllMonitoringRusunData() {
        sharedPreferences.edit().remove(KEY_MONITORING_DATA).apply()
    }
}

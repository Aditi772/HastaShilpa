package com.hastashilpa.app

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BatchViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val dao = db.batchDao()

    val batches = dao.getAllBatches().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addBatch(
        productName: String,
        bambooPoles: String,
        caneStrips: String,
        totalCost: String,
        date: String
    ) {
        viewModelScope.launch {
            dao.insertBatch(
                BatchEntity(
                    productName = productName,
                    bambooPoles = bambooPoles,
                    caneStrips = caneStrips,
                    totalCost = totalCost,
                    date = date
                )
            )
        }
    }

    fun deleteBatch(id: Int) {
        viewModelScope.launch {
            dao.deleteBatch(id)
        }
    }
}
package com.hastashilpa.app

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "batch_table")
data class BatchEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productName: String,
    val bambooPoles: String,
    val caneStrips: String,
    val totalCost: String,
    val date: String
)
package fr.yakantech.cooktok.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "raw_data")
data class RawData(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val url: String,
    val description: String,
    val speechText: String,
    val downloadedAt: Long = System.currentTimeMillis()
)
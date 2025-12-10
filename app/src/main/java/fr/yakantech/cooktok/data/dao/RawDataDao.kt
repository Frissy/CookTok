package fr.yakantech.cooktok.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import fr.yakantech.cooktok.data.entities.RawData

@Dao
interface RawDataDao {
    @Insert
    suspend fun insert(rawData: RawData)

    @Update
    suspend fun update(rawData: RawData)

    @Delete
    suspend fun delete(rawData: RawData)

    /** Exemple d'une query custom. */
    @Query("SELECT * FROM raw_data")
    suspend fun getAllRawData(): List<RawData>
}
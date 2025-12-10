package fr.yakantech.cooktok.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import fr.yakantech.cooktok.data.dao.RawDataDao

import fr.yakantech.cooktok.data.entities.RawData

@Database(entities = [RawData::class], version = 1)
abstract class RawDataDatabase: RoomDatabase() {
    abstract fun rawDataDao(): RawDataDao

    companion object {
        @Volatile
        private var INSTANCE: RawDataDatabase? = null

        fun getDatabase(context: Context): RawDataDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RawDataDatabase::class.java,
                    "raw_data_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }

}
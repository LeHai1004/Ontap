package com.ute.ontap_2415053122213

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PhieuMuon::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun phieuDao(): PhieuMuonDao

    companion object {
        @Volatile
        private var banDuyNhat: AppDatabase? = null

        fun layDatabase(context: Context): AppDatabase =
            banDuyNhat ?: synchronized(this) {
                banDuyNhat ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "so_muon.db"
                ).build().also { banDuyNhat = it }
            }
    }
}
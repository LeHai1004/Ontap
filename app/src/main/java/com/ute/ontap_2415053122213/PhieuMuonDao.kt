package com.ute.ontap_2415053122213

import androidx.room.*

@Dao
interface PhieuMuonDao {
    @Insert
    suspend fun them(phieu: PhieuMuon)

    @Update
    suspend fun sua(phieu: PhieuMuon)

    @Delete
    suspend fun xoa(phieu: PhieuMuon)

    @Query("SELECT * FROM phieu_muon ORDER BY id DESC")
    suspend fun layTatCa(): List<PhieuMuon>

    @Query("SELECT * FROM phieu_muon WHERE id = :id")
    suspend fun layTheoId(id: Int): PhieuMuon?
}
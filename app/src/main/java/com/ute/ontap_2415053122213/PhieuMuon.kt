package com.ute.ontap_2415053122213

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "phieu_muon")
data class PhieuMuon(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nguoiMuon_2213: String,
    val soDienThoai_2213: String,
    val thietBi_2213: String,
    val loai_2213: String,
    val soLuong_2213: Int,
    val kemSac_2213: Boolean,
    val veNha_2213: Boolean,
    val daTra_2213: Boolean = false
)
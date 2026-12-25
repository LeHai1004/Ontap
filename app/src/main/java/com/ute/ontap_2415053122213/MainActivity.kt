package com.ute.ontap_2415053122213

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.switchmaterial.SwitchMaterial
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var edtNguoiMuon: EditText
    private lateinit var edtSoDienThoai: EditText
    private lateinit var edtThietBi: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var rgLoai: RadioGroup
    private lateinit var cbSac: CheckBox
    private lateinit var swVeNha: SwitchMaterial
    private val phieuAdapter = PhieuAdapter()

    private var boLoc = R.id.rbTatCa



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        edtNguoiMuon = findViewById(R.id.edtNguoiMuon)
        edtSoDienThoai = findViewById(R.id.edtSoDienThoai)
        edtThietBi = findViewById(R.id.edtThietBi)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        rgLoai = findViewById(R.id.rgLoai)
        cbSac = findViewById(R.id.cbSac)
        swVeNha = findViewById(R.id.swVeNha)

        findViewById<Button>(R.id.btnLuu).setOnClickListener { luuPhieu_2213() }
        val rv = findViewById<RecyclerView>(R.id.rvPhieu)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = phieuAdapter
        boLoc = savedInstanceState?.getInt("boLoc") ?: R.id.rbTatCa
        val rgLoc = findViewById<RadioGroup>(R.id.rgLoc)
        rgLoc.check(boLoc)
        rgLoc.setOnCheckedChangeListener { _, id ->
            boLoc = id
            taiDanhSach_2213()
        }
    }
    override fun onResume() {
        super.onResume()
        taiDanhSach_2213()
    }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("boLoc", boLoc)
    }

    private fun luuPhieu_2213() {
        val ten = edtNguoiMuon.text.toString().trim()
        val sdt = edtSoDienThoai.text.toString().trim()
        val thietBi = edtThietBi.text.toString().trim()
        val soLuong = edtSoLuong.text.toString().trim().toIntOrNull()

        if (ten.length !in 2..40) {
            edtNguoiMuon.error = "Tên từ 2 đến 40 ký tự"
            return
        }
        if (!sdt.matches(Regex("0\\d{9}"))) {
            edtSoDienThoai.error = "Gồm 10 số, bắt đầu bằng 0"
            return
        }
        if (thietBi.isEmpty()) {
            edtThietBi.error = "Chưa nhập thiết bị"
            return
        }
        if (soLuong == null || soLuong !in 1..5) {
            edtSoLuong.error = "Số lượng từ 1 đến 5"
            return
        }
        if (rgLoai.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Hãy chọn loại thiết bị", Toast.LENGTH_SHORT).show()
            return
        }

        val loai = findViewById<RadioButton>(rgLoai.checkedRadioButtonId).text.toString()
        val phieu = PhieuMuon(
            nguoiMuon_2213 = ten,
            soDienThoai_2213 = sdt,
            thietBi_2213 = thietBi,
            loai_2213 = loai,
            soLuong_2213 = soLuong,
            kemSac_2213 = cbSac.isChecked,
            veNha_2213 = swVeNha.isChecked
        )
        xoaForm_2213()

        lifecycleScope.launch {
            AppDatabase.layDatabase(this@MainActivity).phieuDao().them(phieu)
            taiDanhSach_2213()
            Toast.makeText(this@MainActivity, "Đã lưu phiếu", Toast.LENGTH_SHORT).show()
        }
    }

    private fun xoaForm_2213() {
        listOf(edtNguoiMuon, edtSoDienThoai, edtThietBi, edtSoLuong).forEach { it.text.clear() }
        rgLoai.clearCheck()
        cbSac.isChecked = false
        swVeNha.isChecked = false
    }
    private fun taiDanhSach_2213() {
        lifecycleScope.launch {
            val tatCa = AppDatabase.layDatabase(this@MainActivity).phieuDao().layTatCa()
            (supportFragmentManager.findFragmentById(R.id.fragmentThongKe) as ThongKeFragment).capNhat(tatCa)
            val ketQua = when (boLoc) {
                R.id.rbDangMuon -> tatCa.filter { !it.daTra_2213 }
                R.id.rbDaTra -> tatCa.filter { it.daTra_2213 }
                else -> tatCa
            }
            phieuAdapter.capNhat(ketQua)
        }
    }
}
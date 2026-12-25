package com.ute.ontap_2415053122213

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class ChiTietActivity : AppCompatActivity() {

    private val dao by lazy { AppDatabase.layDatabase(this).phieuDao() }
    private var phieu: PhieuMuon? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chi_tiet)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val id = intent.getIntExtra("id", -1)
        lifecycleScope.launch {
            phieu = dao.layTheoId(id)
            if (phieu == null) finish() else hienPhieu_2213()
        }

        findViewById<Button>(R.id.btnDaTra).setOnClickListener {
            val p = phieu ?: return@setOnClickListener
            val moi = p.copy(daTra_2213 = true)
            phieu = moi
            hienPhieu_2213()
            lifecycleScope.launch { dao.sua(moi) }
        }

        findViewById<Button>(R.id.btnXoa).setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setMessage("Xóa phiếu này?")
                .setNegativeButton("Hủy", null)
                .setPositiveButton("Xóa") { _, _ -> xoaPhieu_2213() }
                .show()
        }

        findViewById<Button>(R.id.btnGoi).setOnClickListener {
            val p = phieu ?: return@setOnClickListener
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${p.soDienThoai_2213}")))
        }

        findViewById<Button>(R.id.btnChiaSe).setOnClickListener {
            val gui = Intent(Intent.ACTION_SEND)
            gui.type = "text/plain"
            gui.putExtra(Intent.EXTRA_TEXT, findViewById<TextView>(R.id.tvThongTin).text.toString())
            startActivity(Intent.createChooser(gui, "Chia sẻ phiếu"))
        }
    }

    private fun hienPhieu_2213() {
        val p = phieu ?: return
        findViewById<TextView>(R.id.tvThongTin).text = """
            Người mượn: ${p.nguoiMuon_2213}
            Số điện thoại: ${p.soDienThoai_2213}
            Thiết bị: ${p.thietBi_2213} (${p.loai_2213})
            Số lượng: ${p.soLuong_2213}
            Kèm sạc: ${if (p.kemSac_2213) "Có" else "Không"}
            Mượn về nhà: ${if (p.veNha_2213) "Có" else "Không"}
            Trạng thái: ${if (p.daTra_2213) "Đã trả" else "Đang mượn"}
        """.trimIndent()
        findViewById<Button>(R.id.btnDaTra).isEnabled = !p.daTra_2213
    }

    private fun batNut_2213(bat: Boolean) {
        listOf(R.id.btnDaTra, R.id.btnXoa, R.id.btnGoi, R.id.btnChiaSe)
            .forEach { findViewById<Button>(it).isEnabled = bat }
    }

    private fun xoaPhieu_2213() {
        val p = phieu ?: return
        batNut_2213(false)
        lifecycleScope.launch {
            dao.xoa(p)
            Snackbar.make(findViewById(R.id.main), "Đã xóa phiếu", Snackbar.LENGTH_LONG)
                .setAction("Hoàn tác") {
                    lifecycleScope.launch {
                        dao.them(p)
                        batNut_2213(true)
                        hienPhieu_2213()
                    }
                }
                .show()
        }
    }
}
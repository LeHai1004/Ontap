package com.ute.ontap_2415053122213

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ThongKeFragment : Fragment(R.layout.fragment_thong_ke) {
    private var noiDung = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (view as TextView).text = noiDung
    }

    fun capNhat(ds: List<PhieuMuon>) {
        val daTra = ds.count { it.daTra_2213 }
        noiDung = "Đang mượn: ${ds.size - daTra} | Đã trả: $daTra"
        (view as? TextView)?.text = noiDung
    }
}
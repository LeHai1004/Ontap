package com.ute.ontap_2415053122213

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PhieuAdapter : RecyclerView.Adapter<PhieuAdapter.DongHolder>() {
    private var ds: List<PhieuMuon> = emptyList()

    class DongHolder(val tv: TextView) : RecyclerView.ViewHolder(tv)

    fun capNhat(moi: List<PhieuMuon>) {
        ds = moi
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DongHolder {
        val tv = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_phieu, parent, false) as TextView
        return DongHolder(tv)
    }

    override fun onBindViewHolder(holder: DongHolder, position: Int) {
        val p = ds[position]
        val trangThai = if (p.daTra_2213) "Đã trả" else "Đang mượn"
        holder.tv.text = "${p.nguoiMuon_2213} - ${p.thietBi_2213} x${p.soLuong_2213} - $trangThai"
    }

    override fun getItemCount() = ds.size
}
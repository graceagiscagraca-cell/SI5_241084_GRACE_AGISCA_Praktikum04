package com.veltix.a5spam_c_241084_grace_praktikum4

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class MahasiswaAdapter(context: Context, private val mahasiswaList: List<Mahasiswa>) :
    ArrayAdapter<Mahasiswa>(context, 0, mahasiswaList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_mahasiswa, parent, false)

        val mahasiswa = mahasiswaList[position]

        val tvNama = view.findViewById<TextView>(R.id.tvItemNama)
        val tvNim = view.findViewById<TextView>(R.id.tvItemNim)

        tvNama.text = mahasiswa.nama
        tvNim.text = mahasiswa.nim

        return view
    }
}
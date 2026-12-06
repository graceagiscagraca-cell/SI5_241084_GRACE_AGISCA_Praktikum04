package com.veltix.a5spam_c_241084_grace_praktikum4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var listView: ListView
    private lateinit var btnTambah: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)
        listView = findViewById(R.id.listMahasiswa)
        btnTambah = findViewById(R.id.btnTambah)

        btnTambah.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java).apply {
                putExtra(FormActivity.EXTRA_SUMBER, "daftar")
            }
            startActivity(intent)
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val adapter = listView.adapter as? MahasiswaAdapter
            val mahasiswa = adapter?.getItem(position)

            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_ID, mahasiswa?.id ?: -1)
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        val listMahasiswa = dbHelper.getAllMahasiswa()
        val adapter = MahasiswaAdapter(this, listMahasiswa)
        listView.adapter = adapter
    }
}
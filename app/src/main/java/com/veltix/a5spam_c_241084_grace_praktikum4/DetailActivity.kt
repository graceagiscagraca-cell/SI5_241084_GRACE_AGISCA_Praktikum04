package com.veltix.a5spam_c_241084_grace_praktikum4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var mahasiswaId: Int = -1

    private lateinit var tvNim: TextView
    private lateinit var tvNama: TextView
    private lateinit var tvAlamat: TextView
    private lateinit var tvJurusan: TextView
    private lateinit var tvNomorHp: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        dbHelper = DatabaseHelper(this)
        mahasiswaId = intent.getIntExtra(EXTRA_ID, -1)

        tvNim = findViewById(R.id.tvNim)
        tvNama = findViewById(R.id.tvNama)
        tvAlamat = findViewById(R.id.tvAlamat)
        tvJurusan = findViewById(R.id.tvJurusan)
        tvNomorHp = findViewById(R.id.tvNomorHp)

        val btnUbah = findViewById<Button>(R.id.btnUbah)
        val btnHapus = findViewById<Button>(R.id.btnHapus)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        if (dbHelper.getMahasiswaById(mahasiswaId) == null) {
            Toast.makeText(this, "Data tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        btnUbah.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java).apply {
                putExtra(FormActivity.EXTRA_ID, mahasiswaId)
                putExtra(FormActivity.EXTRA_SUMBER, "detail")
            }
            startActivity(intent)
        }

        btnHapus.setOnClickListener {
            val mhs = dbHelper.getMahasiswaById(mahasiswaId) ?: return@setOnClickListener
            AlertDialog.Builder(this)
                .setTitle("Hapus Data")
                .setMessage("Hapus ${mhs.nama} (${mhs.nim})?")
                .setPositiveButton("Hapus") { _, _ ->
                    if (dbHelper.deleteMahasiswa(mahasiswaId) > 0) {
                        Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Batal", null)
                .show()
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        tampilkanData()
    }

    private fun tampilkanData() {
        val mahasiswa = dbHelper.getMahasiswaById(mahasiswaId) ?: return
        tvNim.text = mahasiswa.nim
        tvNama.text = mahasiswa.nama
        tvAlamat.text = mahasiswa.alamat
        tvJurusan.text = mahasiswa.jurusan
        tvNomorHp.text = mahasiswa.nomorHp
    }

    companion object {
        const val EXTRA_ID = "extra_id"
    }
}
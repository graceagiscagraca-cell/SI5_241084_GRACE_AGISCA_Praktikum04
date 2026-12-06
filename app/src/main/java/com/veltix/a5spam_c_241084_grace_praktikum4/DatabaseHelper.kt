package com.veltix.a5spam_c_241084_grace_praktikum4

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "mahasiswa.db"
        private const val DATABASE_VERSION = 2 // Dinaikkan ke versi 2 agar tabel ter-update
        const val TABLE_MAHASISWA = "mahasiswa"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = "CREATE TABLE $TABLE_MAHASISWA (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nim TEXT, " +
                "nama TEXT, " +
                "alamat TEXT, " +
                "jurusan TEXT, " +
                "nomor_hp TEXT)"
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_MAHASISWA")
        onCreate(db)
    }

    // Method untuk Insert, Update, Delete, Cek NIM
    fun insertMahasiswa(mhs: Mahasiswa): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nim", mhs.nim)
            put("nama", mhs.nama)
            put("alamat", mhs.alamat)
            put("jurusan", mhs.jurusan)
            put("nomor_hp", mhs.nomorHp)
        }
        return db.insert(TABLE_MAHASISWA, null, values)
    }

    fun updateMahasiswa(mhs: Mahasiswa): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nim", mhs.nim)
            put("nama", mhs.nama)
            put("alamat", mhs.alamat)
            put("jurusan", mhs.jurusan)
            put("nomor_hp", mhs.nomorHp)
        }
        val rows = db.update(TABLE_MAHASISWA, values, "id = ?", arrayOf(mhs.id.toString()))
        return rows > 0
    }

    fun deleteMahasiswa(id: Int): Int {
        val db = writableDatabase
        return db.delete(TABLE_MAHASISWA, "id = ?", arrayOf(id.toString()))
    }

    fun isNimTerdaftar(nim: String, excludeId: Int?): Boolean {
        val db = readableDatabase
        val query = if (excludeId != null) {
            "SELECT * FROM $TABLE_MAHASISWA WHERE nim = ? AND id != ?"
        } else {
            "SELECT * FROM $TABLE_MAHASISWA WHERE nim = ?"
        }
        val args = if (excludeId != null) arrayOf(nim, excludeId.toString()) else arrayOf(nim)
        val cursor = db.rawQuery(query, args)
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    fun getAllMahasiswa(): List<Mahasiswa> {
        val list = mutableListOf<Mahasiswa>()
        val cursor = readableDatabase.query(
            TABLE_MAHASISWA, null, null, null, null, null, "nama ASC"
        )
        cursor.use {
            while (it.moveToNext()) list.add(toMahasiswa(it))
        }
        return list
    }

    fun getMahasiswaById(id: Int): Mahasiswa? {
        val cursor = readableDatabase.query(
            TABLE_MAHASISWA, null, "id = ?", arrayOf(id.toString()), null, null, null
        )
        cursor.use {
            if (it.moveToFirst()) return toMahasiswa(it)
        }
        return null
    }

    private fun toMahasiswa(cursor: Cursor) = Mahasiswa(
        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
        nim = cursor.getString(cursor.getColumnIndexOrThrow("nim")),
        nama = cursor.getString(cursor.getColumnIndexOrThrow("nama")),
        alamat = cursor.getString(cursor.getColumnIndexOrThrow("alamat")),
        jurusan = cursor.getString(cursor.getColumnIndexOrThrow("jurusan")),
        nomorHp = cursor.getString(cursor.getColumnIndexOrThrow("nomor_hp"))
    )
}
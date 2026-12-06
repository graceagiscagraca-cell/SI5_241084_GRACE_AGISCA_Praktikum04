# Praktikum 4 — Intent & Navigasi Activity

## Jawaban Checkpoint

### 1. Mengapa modul ini mengirim id, bukan seluruh objek Mahasiswa? Jelaskan dengan kalimat sendiri.
* Mengirim seluruh objek `Mahasiswa` lewat `Intent` memerlukan `Parcelable` atau `Serializable`, sedangkan `id` bertipe `Int` bisa langsung dikirim melalui `putExtra`.
* Dengan hanya mengirim `id`, layar tujuan akan membaca ulang data terbaru langsung dari database sehingga isi yang tampil selalu sesuai data terkini dan tidak memakai salinan data lama.

### 2. Apa perbedaan finish() dengan menekan tombol Back?
* `finish()` dipanggil langsung di dalam kode untuk menutup Activity saat ini dan mengeluarkannya dari *back stack* (misalnya saat klik tombol **Batal**, **Kembali**, atau setelah simpan/hapus data).
* Tombol **Back** adalah navigasi sistem yang ditekan pengguna untuk menutup layar teratas pada *back stack* dan kembali ke layar sebelumnya.

### 3. Apa yang terjadi bila DetailActivity tidak didaftarkan di AndroidManifest.xml?
* Aplikasi akan mengalami *crash* (`ActivityNotFoundException`) saat mencoba membuka `DetailActivity` lewat `startActivity()`.

# Catatan Minggu 09: Exception Handling

## Yang dikerjakan

Pada minggu 9, pengerjaan berfokus pada penanganan kesalahan dalam sistem Aset-Pinjam. Tiga exception diperbaiki, yaitu PeminjamanBentrokException, KuotaHabisException, dan StatusTidakSahException agar pesan kesalahannya lebih jelas.

Method ubahStatus pada Peminjaman juga diperbaiki agar perubahan status mengikuti aturan yang sudah ditentukan. Selain itu, method ajukan pada JadwalPeminjaman diperbaiki untuk memeriksa bentrok jadwal dan kuota laptop sebelum peminjaman ditambahkan.

## Keputusan desain

- Status DIAJUKAN tidak dihitung sebagai kuota laptop karena belum disetujui.
- Peminjaman berstatus DITOLAK dan DIBATALKAN tidak menghalangi jadwal peminjaman baru.
- Perubahan status harus diperiksa terlebih dahulu. Jika tidak sesuai aturan, status sebelumnya tetap dipertahankan.
- Peminjaman baru hanya ditambahkan setelah pemeriksaan bentrok dan kuota berhasil dilewati.

## Kendala

Saat pengerjaan, sempat muncul error constructor StatusTidakSahException is undefined. Setelah diperiksa, constructor pada file StatusTidakSahException.java belum sesuai dengan pemanggilannya. Bagian tersebut kemudian diperbaiki dan pengujian dijalankan kembali hingga berhasil.

## Penggunaan AI

- Alat yang dipakai: Claude.
- Bagian yang dibantu AI: memahami tugas minggu 9, memperbaiki exception, mengerjakan perubahan status peminjaman, memeriksa bentrok dan kuota, serta membuat tes tambahan.
- Prompt utama:
  - Jelaskan tugas minggu 9 dan langkah pengerjaannya dengan bahasa yang mudah dipahami.
  - Bantu cari penyebab error dan jelaskan cara memperbaikinya.
  - Jelaskan pengertian Exception Handling dengan bahasa sederhana.
- Yang ditambahkan dari saran AI: Tiga tes pada KeputusanMinggu09Test.java untuk memeriksa kuota laptop, peminjaman yang ditolak, dan peminjaman yang dibatalkan.
- Satu hal yang dipahami lebih baik sekarang: Exception Handling membantu program menangani kesalahan dan menjaga agar data tidak berubah ketika proses peminjaman gagal.

## Dokumentasi

### Pengujian Utama Minggu 9
![Pengujian Minggu 9](assets/minggu-09-test.png)

### Hasil Build
![Build Success Minggu 9](assets/minggu-09-build.png)

### Pengujian Tambahan
![Pengujian Keputusan Minggu 9](assets/minggu-09-keputusan-test.png)


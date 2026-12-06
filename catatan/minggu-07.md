# Catatan Minggu 07: Koleksi

## Yang saya kerjakan

Pada minggu ini saya menyelesaikan pengolahan data jadwal peminjaman di JadwalPeminjaman.java. Saya membuat fungsi untuk mengecek jadwal yang bertabrakan, menyusun data berdasarkan waktu mulai, mengelompokkan peminjaman sesuai kode aset, serta menghapus peminjaman berdasarkan ID. Saya juga menambahkan satu pengujian pada BatasBentrokTest.java untuk memastikan aturan waktu berjalan sesuai yang diharapkan.

## Keputusan desain

- Saya menggunakan ArrayList sebagai tempat menyimpan data peminjaman karena semua data dapat dikelola dari satu daftar. Ketika melakukan pengurutan, saya membuat salinan terlebih dahulu agar susunan daftar utama tetap seperti semula.
- Untuk mengelompokkan data, saya menggunakan LinkedHashMap di method `perAset(). Pengelompokan dilakukan berdasarkan kode aset sehingga peminjaman dengan aset yang sama masuk ke kelompok yang sama.
- Dalam pengecekan bentrok, saya menggunakan perbandingan waktu mulai dan waktu selesai. Jika waktu selesai peminjaman lama sama dengan waktu mulai peminjaman baru, hasilnya tidak bentrok.

## Kendala

- Saya perlu memastikan bahwa pengurutan tidak mengubah daftar peminjaman yang asli. Karena itu, saya menggunakan salinan daftar sebelum melakukan proses sorting.
- Pengujian tambahan tidak muncul ketika menjalankan script Minggu 7. Setelah saya coba menjalankan kelas tes secara langsung menggunakan Maven, BatasBentrokTest berhasil dijalankan dengan 1 tes dan tanpa kegagalan.

## Penggunaan AI

- Alat yang dipakai: Claude.
- Bagian yang dibantu AI: memahami penggunaan ArrayList dan LinkedHashMap, menyusun logika empat method di JadwalPeminjaman.java, serta membuat pengujian tambahan untuk batas waktu peminjaman.
- Prompt utama::
  - Jelaskan cara mengurutkan data peminjaman berdasarkan waktu mulai tanpa mengubah daftar utama.
  - Bantu saya memahami cara mengelompokkan data peminjaman berdasarkan kode aset menggunakan LinkedHashMap.
  - Bagaimana cara menguji kondisi ketika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman kedua?
- Bantuan AI digunakan sebagai referensi untuk memahami materi dan menyelesaikan bagian program yang masih belum saya pahami. Selanjutnya, saya mempelajari dan menyesuaikan hasilnya dengan ketentuan tugas.

## Dokumentasi

![Pengujian Minggu 1-7](assets/minggu-07-test.png)

![Build Success](assets/minggu-07-build.png)

![Pengujian Batas Bentrok](assets/minggu-07-batas-bentrok.png)
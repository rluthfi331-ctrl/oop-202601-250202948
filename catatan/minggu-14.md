# Catatan Minggu 14: Integrasi Individu

## Yang saya kerjakan

- Menghubungkan REST API dengan database PostgreSQL menggunakan JDBC.
- Menghubungkan Controller, Service, Repository, dan DAO agar bisa bekerja bersama.
- Membuat Class Diagram untuk menunjukkan hubungan antarclass dalam program.
- Membuat Sequence Diagram untuk menjelaskan urutan proses peminjaman aset.
- Menjalankan pengujian untuk memastikan program berjalan dengan baik.
- Membuka kedua diagram UML menggunakan preview PlantUML di Visual Studio Code.

## Keputusan desain

- Membagi tugas setiap bagian program agar lebih mudah dipahami. Controller menerima permintaan, Service mengatur proses, Repository menghubungkan program dengan penyimpanan data, dan DAO menangani akses database.
- Menggunakan JDBC untuk menghubungkan aplikasi dengan PostgreSQL.
- Membuat Class Diagram agar hubungan antarclass lebih mudah dilihat.
- Membuat Sequence Diagram agar urutan proses peminjaman lebih mudah dipahami.


## Kendala

- API belum berjalan karena konfigurasi Docker Compose belum sesuai. Solusinya adalah memperbaiki konfigurasi dan memeriksa service yang tersedia.
- Pengujian DAO tidak berjalan karena variabel `DB_URL` belum diatur. Solusinya adalah mengatur variabel lingkungan sebelum menjalankan tes.
- Build Docker mengalami kendala karena koneksi internet terputus. Solusinya adalah menggunakan cache Maven agar proses build bisa dilanjutkan.

## Penggunaan AI

- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** memahami hubungan REST API dengan JDBC, Controller, Service, Repository, DAO, serta membantu membuat Class Diagram dan Sequence Diagram.

**Prompt utama:**

1. "Bantu saya menyelesaikan tugas OOP minggu 14 pada project Aset-Pinjam sesuai struktur kode yang sudah ada."
2. "Jelaskan penyebab error pada program saya dan bagaimana cara memperbaikinya dengan bahasa yang mudah dipahami."

**Yang saya ubah atau tolak dari saran AI, dan alasannya:**

Saran dari AI saya pelajari dan sesuaikan dengan isi project agar hasilnya cocok dengan kode program yang sudah dibuat.

**Satu hal yang saya pahami lebih baik sekarang:**

Saya jadi lebih memahami cara menghubungkan aplikasi dengan database PostgreSQL menggunakan JDBC. Selain itu, saya belajar bahwa pengujian perlu dilakukan untuk memastikan fitur yang dibuat bisa berjalan sesuai harapan.

## Dokumentasi
**1. Hasil Pengujian API dan Build Success**

![Hasil Pengujian API](assets/minggu-14-build.png)

**2. Hasil Pengujian Core**

![Hasil Pengujian Core](assets/minggu-14-test.png)


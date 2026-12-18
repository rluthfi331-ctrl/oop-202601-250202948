# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan

Di minggu ini saya mulai menghubungkan aplikasi Aset-Pinjam dengan database. Saya menggunakan PostgreSQL yang dijalankan melalui Docker. Pekerjaan utama saya adalah menyelesaikan bagian DAO agar data dari program Java bisa disimpan dan dibaca kembali dari database.

Ada dua kelas yang saya kerjakan, yaitu JdbcAsetDAO untuk mengelola data aset dan JdbcPeminjamanDAO untuk mengelola data peminjaman. Setelah kedua kelas tersebut dilengkapi, saya mencoba menjalankan pengujian untuk memastikan prosesnya berjalan dengan benar.

## Keputusan desain

Saya tetap memisahkan pengelolaan aset dan peminjaman ke dalam dua kelas DAO. Menurut saya, cara ini membuat kode lebih mudah dipahami karena masing-masing kelas memiliki tugas sendiri.

Untuk menjalankan perintah database, saya menggunakan PreparedStatement. Saya juga memakai try-with-resources supaya koneksi database tidak dibiarkan terbuka setelah proses selesai.

Saat mengambil data peminjaman, data aset dicari melalui AsetDAO. Jadi, saya tidak perlu membuat proses pencarian aset yang sama lagi di dalam kelas peminjaman.

## Kendala

Saat pertama kali menjalankan tes DAO, masih ada beberapa fungsi yang belum selesai karena masih berupa TODO. Akibatnya, pengujian belum semuanya berhasil.

Saya memperbaiki bagian tersebut secara bertahap sampai seluruh tes DAO berhasil. Selain itu, saya juga sempat tidak bisa menjalankan script pengujian karena pengaturan PowerShell membatasi file script. Saya mengatasinya dengan mengizinkan script sementara melalui Execution Policy.

## Penggunaan AI

- **Alat yang dipakai:** Claude.
- **Bagian yang dibantu AI:** Memahami tugas DAO dan JDBC, melengkapi fungsi pada kedua kelas DAO, serta membantu mengatasi kendala saat menjalankan pengujian.
- **Prompt utama:**
  - Jelaskan cara kerja DAO dan JDBC pada project Aset-Pinjam dengan bahasa yang mudah dipahami.
  - Bantu perbaiki method yang masih TODO pada kelas DAO berdasarkan kode dan struktur project yang saya berikan.
- **Yang saya ubah dari saran AI:** Saya menyesuaikan kode dengan nama kelas, method, dan struktur project yang sudah tersedia.
- **Hal yang saya pelajari:** Saya jadi lebih memahami bahwa data yang dibuat dalam program tidak harus hanya tersimpan sementara. Dengan bantuan DAO dan database, data bisa disimpan dan diambil kembali ketika dibutuhkan.

## Dokumentasi

### Hasil Pengujian
![Hasil pengujian Minggu 1-11](assets/minggu-11-test.png)

### Hasil Build
![Build Success](assets/minggu-11-build-success.png)
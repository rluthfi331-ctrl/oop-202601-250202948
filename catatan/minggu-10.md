# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan

Pada minggu ke-10, saya menerapkan Design Pattern Factory dan Strategy pada proyek Aset-Pinjam. Saya membuat AsetFactory untuk mempermudah pembuatan objek Ruang, Laptop, dan AlatLab. Saya juga menyesuaikan LayananDenda agar bisa menggunakan aturan denda yang berbeda. Selain itu, saya membuat pengujian untuk memastikan fitur yang dibuat berjalan sesuai ketentuan.

## Keputusan desain

Saya memilih pola Factory agar proses pembuatan objek aset lebih mudah dan teratur. Sementara itu, pola Strategy digunakan agar aturan denda bisa diganti tanpa perlu mengubah banyak bagian program. Dengan begitu, kode menjadi lebih mudah digunakan dan dikembangkan.

## Kendala

Kendala yang saya alami adalah menyesuaikan data yang dibutuhkan oleh setiap jenis aset pada Factory. Saya juga sempat mengalami masalah format file Java saat menjalankan pengujian. Setelah memperbaikinya, pengujian dapat berjalan dengan baik dan tidak ditemukan kesalahan.

## Penggunaan AI

- Alat yang dipakai: Claude.
- Bagian yang dibantu AI: Pembuatan AsetFactory, penyesuaian LayananDenda, dan pengujian.
- Prompt utama:
  1. Buatkan Factory untuk membuat objek Ruang, Laptop, dan AlatLab.
  2. Sesuaikan LayananDenda agar menggunakan pola Strategy.
  3. Buatkan pengujian untuk Factory dan Strategy.
- Yang saya ubah dari saran AI: Saya menyesuaikan kode dengan struktur proyek yang sudah dibuat sebelumnya agar tidak bertentangan dengan kode lainnya.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih memahami fungsi Factory untuk membuat objek dan Strategy untuk menggunakan aturan yang bisa diganti sesuai kebutuhan.

## Dokumentasi

### Pengujian Keseluruhan
![Build Minggu 10](assets/minggu-10-build.png)

### Build Success
![Build Success Minggu 10](assets/minggu-10-build-success.png)

### Hasil Pengujian Minggu 10
![Test Minggu 10](assets/minggu-10-test.png)
# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan

Di minggu ini, saya mulai mendokumentasikan rancangan program Aset-Pinjam. Saya membuat Class Diagram untuk melihat susunan kelas beserta hubungannya. Selain itu, saya membuat Sequence Diagram yang menunjukkan bagaimana proses pengajuan peminjaman berjalan, termasuk saat jadwal tidak bentrok dan saat pengajuan ditolak. Semua diagram saya buat melalui Draw.io.

## Keputusan desain

Saya menggunakan kelas-kelas yang memang sudah tersedia di dalam proyek sebagai dasar pembuatan diagram. Dengan cara ini, dokumentasi yang dibuat tetap menggambarkan program yang sedang dikerjakan. Untuk SOLID, saya mengambil dua prinsip yang paling terlihat dari struktur kelas program.

## Kendala

Awalnya saya masih bingung membedakan hubungan antarclass dan urutan komunikasi pada Sequence Diagram. Saya juga perlu memastikan bahwa isi diagram tidak hanya terlihat benar, tetapi memang sesuai dengan kode. Setelah memeriksa kembali beberapa kelas dan menyesuaikan diagram, saya mulai memahami cara menggambarkannya.

## Penggunaan AI

- Alat yang dipakai: Claude
- Bagian yang dibantu AI: Membantu saya memahami hubungan antarclass, menyusun alur Sequence Diagram, dan mengenali prinsip SOLID dalam kode.
- Prompt utama:
  1. Bantu saya memahami pekerjaan Minggu 6 dari awal sampai selesai dengan penjelasan sederhana.
  2. Bagaimana cara menentukan hubungan antarclass dari kode Java yang sudah saya buat?
  3. Bantu gambarkan proses pengajuan peminjaman dengan dua kemungkinan hasil, yaitu berhasil dan bentrok.
  4. Periksa struktur kode saya untuk menemukan prinsip SOLID yang benar-benar digunakan.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya tidak langsung memakai semua saran AI. Beberapa bagian saya sesuaikan kembali supaya nama kelas, hubungan, dan alur diagram tetap mengikuti kode proyek.
- Satu hal yang saya pahami lebih baik sekarang: Saya mulai mengerti bahwa UML digunakan untuk menjelaskan susunan dan alur program, sedangkan SOLID membantu menjaga pembagian tanggung jawab kode.
## Dokumentasi Pengujian

![Pengujian Minggu 6](assets/minggu-06-test.png)

![Build Success Minggu 6](assets/minggu-06-build.png)
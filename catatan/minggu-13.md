
# Catatan Minggu 13: REST API Lanjutan dan Modern OOP

## 1. Yang Saya Kerjakan

Pada minggu ke-13, saya melanjutkan pengerjaan REST API dengan menambahkan validasi data dan penanganan error. Validasi digunakan untuk memeriksa data yang dimasukkan sebelum diproses oleh sistem. Saya juga menambahkan laporan untuk menghitung jumlah aset berdasarkan jenisnya.

Selain itu, saya membuat class Halaman<T> untuk menampung data dengan tipe yang berbeda. Dengan begitu, class tersebut bisa digunakan kembali tanpa harus membuat class baru untuk setiap jenis data.

## 2. Keputusan Desain

- **Validasi input:** Saya menggunakan @NotBlank, @NotNull, dan @Min untuk memeriksa data yang dimasukkan.
- **Penanganan error:** Saya menggunakan GlobalExceptionHandler agar pesan kesalahan memiliki bentuk yang sama, misalnya ketika data tidak valid, aset tidak ditemukan, atau kode aset sudah digunakan.
- **Stream dan Lambda:** Saya menggunakan Stream dan Lambda untuk menghitung jumlah aset berdasarkan jenisnya.
- **Generics:** Saya membuat Halaman<T> agar satu class bisa digunakan untuk menyimpan berbagai jenis data.

## 3. Kendala

Saat membuat file Java, saya mengalami masalah encoding sehingga proses compile gagal. Masalah tersebut disebabkan oleh UTF-8 BOM pada file. Saya mengatasinya melalui PowerShell, kemudian mencoba compile kembali dan berhasil.


## 4. Pengujian

Saya melakukan pengujian menggunakan Maven, Postman, dan Swagger UI untuk memastikan fitur yang dibuat berjalan dengan baik. Hasil pengujian menunjukkan:

- Pengujian khusus Minggu 13: 7 tes berhasil.
- Pengujian API: 13 tes, tanpa kegagalan.
- Pengujian Core: 79 tes, dengan 10 tes dilewati.
- Pengujian OpenAPI melalui Postman berhasil dengan status 200 OK.
- Dokumentasi endpoint berhasil ditampilkan melalui Swagger UI.
- Tidak ada tes yang gagal atau mengalami error.

Hasil akhirnya menunjukkan BUILD SUCCESS.


## 5. Penggunaan AI

- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** Membantu memahami validasi input, penanganan error, Stream, Lambda, dan Generics.
- **Prompt utama:** Bagaimana cara menambahkan validasi input dan penanganan error serta menggunakan Stream dan Generics pada project Aset-Pinjam?
- **Yang saya ubah atau sesuaikan dari saran AI:** Saya menyesuaikan kode dengan susunan folder dan class yang sudah ada di project.
- **Hal yang saya pahami:** Saya memahami cara memeriksa data sebelum diproses, menangani kesalahan pada API, dan menggunakan Stream serta Generics dalam Java.

## 6. Dokumentasi 

### Pengujian Modul Core
![Hasil pengujian Core](assets/minggu-13-test-core.png)

### Pengujian Modul API
![Hasil pengujian API](assets/minggu-13-test-api.png)

### Dokumentasi OpenAPI melalui Postman
![OpenAPI Postman](assets/minggu-13-openapi-postman.png)

### Tampilan Swagger UI
![Swagger UI](assets/minggu-13-swagger-ui.png)
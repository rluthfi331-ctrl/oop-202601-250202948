# Minggu 12: REST API Dasar dengan Spring Boot

## Yang Saya Kerjakan
Pada minggu ke-12, saya membuat REST API menggunakan Spring Boot untuk mengelola data aset. Saya mengerjakan AsetController dan AsetService agar proses menerima permintaan dan mengelola data aset memiliki tugas masing-masing.
Saya membuat beberapa fitur API yang dapat digunakan untuk menambahkan data aset, menampilkan seluruh data aset, mencari aset berdasarkan kode, dan menghapus data aset. Dalam pengerjaannya, saya menggunakan InMemoryAsetRepository sebagai tempat penyimpanan sementara dan AsetFactory dari modul Core untuk membuat objek aset.

## Keputusan Desain
Saya menggunakan AsetController untuk menerima request dari pengguna, sedangkan AsetService digunakan untuk mengatur proses pengelolaan data aset. Data dari AsetRequest disesuaikan dengan jenis aset yang dipilih, yaitu RUANG, LAPTOP, atau ALAT_LAB. Setiap jenis aset memiliki atribut yang berbeda, sehingga atribut yang tidak diperlukan tidak perlu diisi. Respons API menggunakan format JSON yang berisi kode, nama, jenis, status, dan kondisi aset.

## Kendala
Saat menjalankan aplikasi, saya sempat mengalami masalah karena port 8080 sedang digunakan oleh proses lain sehingga Spring Boot tidak bisa langsung dijalankan. Saya mencari proses yang menggunakan port tersebut, kemudian menghentikannya agar aplikasi bisa berjalan kembali. Selain itu, saya juga sempat melakukan penyesuaian pada penanganan kesalahan agar ketika aset tidak ditemukan, API memberikan status 404 beserta pesan kesalahan dalam format JSON. Setelah beberapa penyesuaian, aplikasi berhasil dijalankan dan endpoint dapat diuji melalui Swagger UI.

## Penggunaan AI
- **Alat yang dipakai:** ChatGPT.
- **Bagian yang dibantu AI:** Membantu mengatasi kendala saat menjalankan Spring Boot.
- **Prompt utama:** Bagaimana cara mengatasi Spring Boot yang tidak bisa dijalankan?
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menghentikan proses yang menggunakan port 8080 dan memperbaiki penanganan error agar API menampilkan pesan ketika aset tidak ditemukan.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya memahami bahwa keberhasilan REST API tidak hanya dilihat dari data yang berhasil ditambahkan atau ditampilkan, tetapi juga dari respons yang diberikan setelah data dihapus. Saya belajar memastikan data yang sudah dihapus benar-benar tidak bisa ditemukan lagi melalui endpoint GET.

## Pengujian

Pengujian REST API dilakukan secara manual melalui Swagger UI pada alamat `http://localhost:8080/swagger-ui.html`. 

Saya mencoba beberapa endpoint untuk memastikan setiap fitur berjalan sesuai fungsinya. Hasil pengujian yang saya lakukan yaitu:

1. POST `/api/aset` berhasil menambahkan aset dengan respons **201 Created**.
2. GET `/api/aset` berhasil menampilkan daftar aset.
3. DELETE `/api/aset/{kode}` berhasil menghapus aset dengan respons **204 No Content**.
4. GET `/api/aset/{kode}` setelah penghapusan menghasilkan **404 Not Found**, yang menunjukkan bahwa aset sudah tidak ditemukan.

## Dokumentasi 


### 1. POST Aset
![POST Aset](assets/minggu-12-post.png)

### 2. GET Semua Aset
![GET Semua Aset](assets/minggu-12-get-all.png)

### 3. DELETE Aset
![DELETE Aset](assets/minggu-12-delete.png)

### 4. GET Aset Setelah Dihapus (404)
![GET Aset 404](assets/minggu-12-delete-404.png)
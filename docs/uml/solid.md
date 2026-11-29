# Analisis Prinsip SOLID

## 1. Single Responsibility Principle (SRP)
AsetController bertugas menangani permintaan API, sedangkan AsetService mengelola proses aset. Jadi, setiap kelas memiliki tugas yang berbeda.

## 2. Dependency Inversion Principle (DIP)
AsetService menggunakan interface AsetRepository, bukan langsung bergantung pada InMemoryAsetRepository. Dengan begitu, jenis penyimpanan data bisa diganti tanpa banyak mengubah kode.

## Kesimpulan
Penerapan SRP dan DIP membuat kode Aset-Pinjam lebih terstruktur dan mudah dikembangkan.
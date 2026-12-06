
# Asumsi Minggu 7

## Aturan Batas Waktu

Peminjaman dianggap tidak bentrok apabila waktu selesai peminjaman sebelumnya sama dengan waktu mulai peminjaman berikutnya.

Contohnya, peminjaman pertama berlangsung pukul 09.00–11.00 dan peminjaman kedua berlangsung pukul 11.00–13.00. Kedua peminjaman tersebut tidak dianggap bentrok karena waktunya tidak saling bertumpuk.

## Struktur Data

Saya menggunakan ArrayList untuk menyimpan daftar peminjaman karena data perlu ditambahkan, diurutkan, dikelompokkan, dan dihapus.

Untuk pengelompokan berdasarkan kode aset, saya menggunakan LinkedHashMap agar data tersusun berdasarkan urutan pertama kali dimasukkan.

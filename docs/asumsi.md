
# Asumsi dan Keputusan Bisnis Aset-Pinjam

Dokumen ini berisi keputusan yang diambil untuk aturan bisnis yang belum dijelaskan secara rinci. Setiap keputusan digunakan sebagai pedoman dalam pengembangan program.

## A-01. Batas Waktu Peminjaman

**Pertanyaan:** Apakah peminjaman pukul 09.00–11.00 dan 11.00–13.00 pada aset yang sama dianggap bentrok?

**Keputusan:** Tidak bentrok jika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya.

**Alasan:** Kedua peminjaman tidak menggunakan aset pada waktu yang bersamaan.

**Dampak pada kode:** Pemeriksaan bentrok pada JadwalPeminjaman menggunakan perbandingan rentang waktu.

**Tes:** BatasBentrokTest.java. Sudah diuji.

## A-02. Perhitungan Denda Keterlambatan

**Pertanyaan:** Bagaimana denda dihitung jika keterlambatan hanya satu menit atau mencapai 25 jam?

**Keputusan:** Keterlambatan sebagian hari dibulatkan ke atas menjadi satu hari penuh. Keterlambatan 25 jam dihitung menjadi dua hari.

**Alasan:** Perhitungan menggunakan satuan hari penuh agar aturan denda lebih sederhana dan konsisten.

**Dampak pada kode:** Perhitungan denda menggunakan pembulatan ke atas berdasarkan jumlah jam keterlambatan.

**Tes:** Belum ada tes khusus yang ditunjukkan.

## A-03. Peminjaman Aset yang Sama

**Pertanyaan:** Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?

**Keputusan:** Tidak diperbolehkan apabila waktu peminjaman saling bertumpang tindih. Jika waktunya tidak bertumpang tindih, pengajuan dapat dilakukan.

**Alasan:** Aset tidak mungkin digunakan oleh dua peminjaman pada waktu yang sama.

**Dampak pada kode:** Pemeriksaan bentrok dilakukan berdasarkan kode aset dan rentang waktu.

**Tes:** Belum ada tes khusus untuk aturan ini.

## A-04. Kondisi Aset Saat Pengembalian

**Pertanyaan:** Siapa yang menanggung biaya jika kondisi aset memburuk dan tidak ada saksi?

**Keputusan:** Kondisi aset harus diperiksa oleh petugas saat pengembalian. Jika penyebab kerusakan belum dapat dipastikan, tanggung jawab biaya tidak langsung dibebankan kepada peminjam.

**Alasan:** Penetapan tanggung jawab perlu didasarkan pada pemeriksaan, bukan dugaan.

**Dampak pada kode:** Pemeriksaan kondisi dan pencatatan oleh petugas perlu diperhatikan dalam proses pengembalian.

**Tes:** Belum ada tes khusus.

## A-05. Aset Rusak Sebelum Serah Terima

**Pertanyaan:** Apa yang terjadi jika aset yang sudah disetujui ternyata rusak sebelum diserahkan?

**Keputusan:** Aset tidak boleh diserahkan jika sudah tidak memenuhi syarat peminjaman. Petugas harus memeriksa kondisi aset terlebih dahulu.

**Alasan:** Aset yang rusak berat tidak boleh digunakan untuk peminjaman.

**Dampak pada kode:** Pemeriksaan status dan kondisi aset dilakukan sebelum proses serah terima.

**Tes:** Belum ada tes khusus.

## A-06. Pembatalan Mendadak

**Pertanyaan:** Apakah pembatalan kurang dari satu jam sebelum waktu mulai dikenai sanksi dan apakah pengajuan dapat langsung dibatalkan?

**Keputusan:** Pengajuan berstatus DIAJUKAN tidak dapat langsung dibatalkan. Pembatalan dilakukan setelah pengajuan disetujui. Untuk sementara, pembatalan mendadak belum dikenai denda khusus.

**Alasan:** Alur status peminjaman harus mengikuti perpindahan status yang sudah ditentukan.

**Dampak pada kode:** Perubahan status diperiksa melalui metode ubahStatus pada Peminjaman.

**Tes:** Belum ada tes khusus untuk seluruh ketentuan ini.

## A-07. Pengaruh Status terhadap Jadwal dan Kuota

**Pertanyaan:** Apakah peminjaman DITOLAK atau DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN dihitung dalam kuota laptop?

**Keputusan:** DITOLAK dan DIBATALKAN tidak menempati jadwal. Status DIAJUKAN juga tidak dihitung dalam kuota laptop.

**Alasan:** Kuota hanya menghitung peminjaman yang sudah disetujui atau sedang dipinjam.

**Dampak pada kode:** Pemeriksaan jadwal dan kuota memperhatikan status peminjaman.

**Tes:** KeputusanMinggu09Test.java. Sudah diuji.

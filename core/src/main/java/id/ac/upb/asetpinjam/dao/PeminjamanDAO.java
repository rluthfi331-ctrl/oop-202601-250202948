package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.util.List;
import java.util.Optional;

/** DAO untuk mengakses data peminjaman. */
public interface PeminjamanDAO {

    /** Menyimpan peminjaman baru. Peminjam dan aset harus sudah ada di database. */
    void simpan(Peminjaman peminjaman);

    Optional<Peminjaman> cariById(String id);

    /** Mengambil seluruh peminjaman berdasarkan waktu mulai. */
    List<Peminjaman> semua();

    /** False jika id tidak ditemukan. */
    boolean perbaruiStatus(String id, StatusPeminjaman status);
}

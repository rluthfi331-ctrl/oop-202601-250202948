
package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(
            Supplier<Connection> sumberKoneksi,
            AsetDAO asetDao) {
        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman peminjaman) {
        String sql = """
            INSERT INTO peminjaman (
                id, peminjam_id, aset_kode, mulai, selesai, status
            ) VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, peminjaman.getId());
            ps.setString(2, peminjaman.getPeminjam().id());
            ps.setString(3, peminjaman.getAset().getKode());
            ps.setTimestamp(4, Timestamp.valueOf(peminjaman.getMulai()));
            ps.setTimestamp(5, Timestamp.valueOf(peminjaman.getSelesai()));
            ps.setString(6, peminjaman.getStatus().name());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                "Gagal menyimpan peminjaman", e
            );
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = """
            SELECT p.id, p.peminjam_id, pm.nama AS nama_peminjam,
                   p.aset_kode, p.mulai, p.selesai, p.status
            FROM peminjaman p
            JOIN peminjam pm ON p.peminjam_id = pm.id
            WHERE p.id = ?
            """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, id);

            String idPeminjaman;
            String idPeminjam;
            String namaPeminjam;
            String kodeAset;
            LocalDateTime mulai;
            LocalDateTime selesai;
            StatusPeminjaman status;

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                idPeminjaman = rs.getString("id");
                idPeminjam = rs.getString("peminjam_id");
                namaPeminjam = rs.getString("nama_peminjam");
                kodeAset = rs.getString("aset_kode");
                mulai = rs.getTimestamp("mulai").toLocalDateTime();
                selesai = rs.getTimestamp("selesai").toLocalDateTime();
                status = StatusPeminjaman.valueOf(rs.getString("status"));
            }

            Optional<Aset> hasilAset = asetDao.cariByKode(kodeAset);

            if (hasilAset.isEmpty()) {
                throw new IllegalStateException(
                    "Aset peminjaman tidak ditemukan: " + kodeAset
                );
            }

            Peminjam peminjam = new Peminjam(idPeminjam, namaPeminjam);
            Peminjaman peminjaman = new Peminjaman(
                idPeminjaman,
                peminjam,
                hasilAset.get(),
                mulai,
                selesai
            );

            peminjaman.setStatusDariPenyimpanan(status);

            return Optional.of(peminjaman);

        } catch (SQLException e) {
            throw new DataAksesException(
                "Gagal mencari peminjaman", e
            );
        }
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        String sql = """
            UPDATE peminjaman
            SET status = ?
            WHERE id = ?
            """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setString(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException(
                "Gagal memperbarui status peminjaman", e
            );
        }
    }
}

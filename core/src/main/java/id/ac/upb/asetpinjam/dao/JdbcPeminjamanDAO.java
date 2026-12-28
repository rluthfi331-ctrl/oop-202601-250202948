package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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

            DataPeminjaman data;

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                data = bacaData(rs);
            }

            return Optional.of(buatModel(data));

        } catch (SQLException e) {
            throw new DataAksesException(
                "Gagal mencari peminjaman", e
            );
        }
    }

    @Override
    public List<Peminjaman> semua() {
        String sql = """
            SELECT p.id, p.peminjam_id, pm.nama AS nama_peminjam,
                   p.aset_kode, p.mulai, p.selesai, p.status
            FROM peminjaman p
            JOIN peminjam pm ON p.peminjam_id = pm.id
            ORDER BY p.mulai ASC, p.id ASC
            """;

        List<DataPeminjaman> data = new ArrayList<>();

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                data.add(bacaData(rs));
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                "Gagal mengambil semua peminjaman", e
            );
        }

        List<Peminjaman> hasil = new ArrayList<>();

        for (DataPeminjaman item : data) {
            hasil.add(buatModel(item));
        }

        return hasil;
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

    private DataPeminjaman bacaData(ResultSet rs) throws SQLException {
        return new DataPeminjaman(
            rs.getString("id"),
            rs.getString("peminjam_id"),
            rs.getString("nama_peminjam"),
            rs.getString("aset_kode"),
            rs.getTimestamp("mulai").toLocalDateTime(),
            rs.getTimestamp("selesai").toLocalDateTime(),
            StatusPeminjaman.valueOf(rs.getString("status"))
        );
    }

    private Peminjaman buatModel(DataPeminjaman data) {
        Optional<Aset> hasilAset = asetDao.cariByKode(data.kodeAset());

        if (hasilAset.isEmpty()) {
            throw new IllegalStateException(
                "Aset peminjaman tidak ditemukan: " + data.kodeAset()
            );
        }

        Peminjam peminjam = new Peminjam(
            data.idPeminjam(),
            data.namaPeminjam()
        );

        Peminjaman peminjaman = new Peminjaman(
            data.id(),
            peminjam,
            hasilAset.get(),
            data.mulai(),
            data.selesai()
        );

        peminjaman.setStatusDariPenyimpanan(data.status());

        return peminjaman;
    }

    private record DataPeminjaman(
        String id,
        String idPeminjam,
        String namaPeminjam,
        String kodeAset,
        LocalDateTime mulai,
        LocalDateTime selesai,
        StatusPeminjaman status
    ) {}
}

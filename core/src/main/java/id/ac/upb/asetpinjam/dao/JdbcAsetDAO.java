
package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;

public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
        String sql = """
            INSERT INTO aset (
                kode, nama, jenis, status, kondisi,
                kapasitas, spesifikasi, nomor_inventaris,
                laboratorium, tingkat_risiko
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, aset.getKode());
            ps.setString(2, aset.getNama());
            ps.setString(3, aset.getJenis().name());
            ps.setString(4, aset.getStatus().name());
            ps.setString(5, aset.getKondisi().name());

            ps.setObject(6, null);
            ps.setObject(7, null);
            ps.setObject(8, null);
            ps.setObject(9, null);
            ps.setObject(10, null);

            if (aset instanceof Ruang ruang) {
                ps.setInt(6, ruang.getKapasitas());
            } else if (aset instanceof Laptop laptop) {
                ps.setString(7, laptop.getSpesifikasi());
                ps.setString(8, laptop.getNomorInventaris());
            } else if (aset instanceof AlatLab alat) {
                ps.setString(9, alat.getLaboratorium());
                ps.setString(10, alat.getTingkatRisiko().name());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan aset", e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT * FROM aset WHERE kode = ?";

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(bacaAset(rs));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari aset", e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT * FROM aset ORDER BY kode";
        List<Aset> daftar = new ArrayList<>();

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(bacaAset(rs));
            }

            return daftar;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil semua aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        String sql = """
            UPDATE aset
            SET nama = ?, status = ?, kondisi = ?
            WHERE kode = ?
            """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, aset.getNama());
            ps.setString(2, aset.getStatus().name());
            ps.setString(3, aset.getKondisi().name());
            ps.setString(4, aset.getKode());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui aset", e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, kode);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus aset", e);
        }
    }

    private Aset bacaAset(ResultSet rs) throws SQLException {
        JenisAset jenis = JenisAset.valueOf(rs.getString("jenis"));

        Aset aset;

        switch (jenis) {
            case RUANG:
                aset = AsetFactory.buat(
                    jenis,
                    rs.getString("kode"),
                    rs.getString("nama"),
                    String.valueOf(rs.getInt("kapasitas"))
                );
                break;

            case LAPTOP:
                aset = AsetFactory.buat(
                    jenis,
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("spesifikasi"),
                    rs.getString("nomor_inventaris")
                );
                break;

            case ALAT_LAB:
                aset = AsetFactory.buat(
                    jenis,
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("laboratorium"),
                    rs.getString("tingkat_risiko")
                );
                break;

            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal");
        }

        aset.setStatus(StatusAset.valueOf(rs.getString("status")));
        aset.setKondisi(Kondisi.valueOf(rs.getString("kondisi")));

        return aset;
    }
}

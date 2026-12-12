
package id.ac.upb.asetpinjam.jadwal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/**
 * Jadwal peminjaman di memori.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah peminjaman tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /** Memeriksa bentrok pada aset yang sama. */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman lama : daftar) {

            if (lama.getStatus() == StatusPeminjaman.DITOLAK
                    || lama.getStatus() == StatusPeminjaman.DIBATALKAN) {
                continue;
            }

            boolean asetSama = Objects.equals(
                    lama.getAset().getKode(),
                    baru.getAset().getKode()
            );

            boolean waktuBentrok =
                    baru.getMulai().isBefore(lama.getSelesai())
                    && baru.getSelesai().isAfter(lama.getMulai());

            if (asetSama && waktuBentrok) {
                return true;
            }
        }

        return false;
    }

    /** Mengurutkan peminjaman berdasarkan waktu mulai. */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Peminjaman::getMulai));
        return hasil;
    }

    /** Mengelompokkan peminjaman berdasarkan kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new LinkedHashMap<>();

        for (Peminjaman peminjaman : daftar) {
            String kodeAset = peminjaman.getAset().getKode();

            hasil.computeIfAbsent(kodeAset, k -> new ArrayList<>())
                    .add(peminjaman);
        }

        return hasil;
    }

    /** Menghapus peminjaman berdasarkan ID. */
    public boolean hapus(String id) {
        return daftar.removeIf(
                peminjaman -> Objects.equals(peminjaman.getId(), id)
        );
    }

    /**
     * Memeriksa bentrok dan kuota sebelum menambahkan pengajuan.
     */
    public void ajukan(Peminjaman baru) {

        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(
                    baru.getAset().getKode()
            );
        }

        if (baru.getAset() instanceof Laptop) {
            String idPeminjam = baru.getPeminjam().id();

            long jumlahLaptop = daftar.stream()
                    .filter(p -> p.getAset() instanceof Laptop)
                    .filter(p -> Objects.equals(
                            p.getPeminjam().id(), idPeminjam
                    ))
                    .filter(p -> p.getStatus() == StatusPeminjaman.DISETUJUI
                            || p.getStatus() == StatusPeminjaman.DIPINJAM)
                    .count();

            if (jumlahLaptop >= kuotaLaptop) {
                throw new KuotaHabisException(idPeminjam, kuotaLaptop);
            }
        }

        daftar.add(baru);
    }
}

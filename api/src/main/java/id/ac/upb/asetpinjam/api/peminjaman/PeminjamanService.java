
package id.ac.upb.asetpinjam.api.peminjaman;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import id.ac.upb.asetpinjam.api.aset.AsetRepository;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.dao.PeminjamanDAO;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

@Service
public class PeminjamanService {

    private final PeminjamanDAO peminjamanDAO;
    private final AsetRepository asetRepository;
    private final LayananDenda layananDenda;

    public PeminjamanService(
            PeminjamanDAO peminjamanDAO,
            AsetRepository asetRepository,
            LayananDenda layananDenda) {
        this.peminjamanDAO = peminjamanDAO;
        this.asetRepository = asetRepository;
        this.layananDenda = layananDenda;
    }

    public PeminjamanResponse ajukan(PeminjamanRequest request) {
        Aset aset = asetRepository.cariByKode(request.kodeAset())
            .orElseThrow(() -> new IllegalArgumentException(
                "Aset tidak ditemukan: " + request.kodeAset()
            ));

        if (!aset.bisaDipinjam()) {
            throw new IllegalArgumentException(
                "Aset tidak tersedia untuk dipinjam"
            );
        }

        if (!request.selesai().isAfter(request.mulai())) {
            throw new IllegalArgumentException(
                "Waktu selesai harus setelah waktu mulai"
            );
        }

        if (aset instanceof Ruang) {
            long durasiMenit = Duration.between(
                request.mulai(), request.selesai()
            ).toMinutes();

            if (durasiMenit >
                    Varian.aktif().batasDurasiJam * 60L) {
                throw new IllegalArgumentException(
                    "Durasi peminjaman ruang melebihi batas "
                    + Varian.aktif().batasDurasiJam + " jam"
                );
            }
        }

        Peminjam peminjam = new Peminjam(
            request.peminjamId(),
            request.namaPeminjam()
        );

        Peminjaman baru = new Peminjaman(
            UUID.randomUUID().toString(),
            peminjam,
            aset,
            request.mulai(),
            request.selesai()
        );

        JadwalPeminjaman jadwal = buatJadwal();
        jadwal.ajukan(baru);

        peminjamanDAO.simpan(baru);

        return PeminjamanResponse.dari(baru);
    }

    public List<PeminjamanResponse> semua() {
        return peminjamanDAO.semua()
            .stream()
            .map(PeminjamanResponse::dari)
            .toList();
    }

    public PeminjamanResponse cari(String id) {
        Peminjaman p = cariPeminjaman(id);
        return PeminjamanResponse.dari(p);
    }

    public PeminjamanResponse setujui(String id) {
        return ubahStatus(id, StatusPeminjaman.DISETUJUI);
    }

    public PeminjamanResponse pinjam(String id) {
        Peminjaman p = cariPeminjaman(id);

        if (!p.getAset().bisaDipinjam()) {
            throw new IllegalArgumentException(
                "Aset tidak tersedia untuk diserahkan"
            );
        }

        p.ubahStatus(StatusPeminjaman.DIPINJAM);

        Aset aset = p.getAset();
        aset.setStatus(StatusAset.DIPINJAM);

        asetRepository.perbarui(aset);
        peminjamanDAO.perbaruiStatus(
            id, StatusPeminjaman.DIPINJAM
        );

        return PeminjamanResponse.dari(p);
    }

    public PeminjamanResponse kembalikan(String id) {
        Peminjaman p = cariPeminjaman(id);
        p.ubahStatus(StatusPeminjaman.DIKEMBALIKAN);

        Aset aset = p.getAset();
        aset.setStatus(StatusAset.TERSEDIA);

        asetRepository.perbarui(aset);
        peminjamanDAO.perbaruiStatus(
            id, StatusPeminjaman.DIKEMBALIKAN
        );

        long denda = hitungDenda(p);

        return PeminjamanResponse.dari(p, denda);
    }

    private PeminjamanResponse ubahStatus(
            String id, StatusPeminjaman status) {
        Peminjaman p = cariPeminjaman(id);
        p.ubahStatus(status);

        peminjamanDAO.perbaruiStatus(id, status);

        return PeminjamanResponse.dari(p);
    }

    private Peminjaman cariPeminjaman(String id) {
        return peminjamanDAO.cariById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Peminjaman tidak ditemukan: " + id
            ));
    }

    private JadwalPeminjaman buatJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(
            Varian.aktif().kuotaLaptop
        );

        peminjamanDAO.semua().forEach(jadwal::tambah);

        return jadwal;
    }

    private long hitungDenda(Peminjaman p) {
        LocalDateTime sekarang = LocalDateTime.now();

        if (!sekarang.isAfter(p.getSelesai())) {
            return 0;
        }

        long milidetikTerlambat = Duration.between(
            p.getSelesai(), sekarang
        ).toMillis();

        long satuHari = 24L * 60 * 60 * 1000;

        int hariTerlambat = (int) (
            (milidetikTerlambat + satuHari - 1) / satuHari
        );

        return layananDenda.hitung(
            p.getAset(), hariTerlambat
        );
    }
}

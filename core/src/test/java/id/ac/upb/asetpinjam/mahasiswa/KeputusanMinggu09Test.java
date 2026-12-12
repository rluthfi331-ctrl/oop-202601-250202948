package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThatCode;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static id.ac.upb.asetpinjam.TestSupport.laptop;
import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

@Tag("week9")
class KeputusanMinggu09Test {

    @Test
    void pengajuanBelumDihitungSebagaiKuotaLaptop() {
        int kuota = Varian.aktif().kuotaLaptop;
        JadwalPeminjaman jadwal = new JadwalPeminjaman(kuota);
        var budi = peminjam("P-BUDI");

        for (int i = 1; i <= kuota; i++) {
            jadwal.tambah(pinjam(
                "pending-" + i, budi,
                laptop("L-PENDING-" + i), 8, 9
            ));
        }

        Peminjaman baru = pinjam(
            "baru", budi, laptop("L-BARU"), 8, 9
        );

        assertThatCode(() -> jadwal.ajukan(baru))
            .doesNotThrowAnyException();
    }

    @Test
    void peminjamanDitolakTidakMenghalangiJadwal() {
        JadwalPeminjaman jadwal =
            new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        Peminjaman lama = pinjam(
            "lama", peminjam("P1"), ruang("R-1"), 9, 11
        );

        lama.ubahStatus(StatusPeminjaman.DITOLAK);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam(
            "baru", peminjam("P2"), ruang("R-1"), 9, 11
        );

        assertThatCode(() -> jadwal.ajukan(baru))
            .doesNotThrowAnyException();
    }

    @Test
    void peminjamanDibatalkanTidakMenghalangiJadwal() {
        JadwalPeminjaman jadwal =
            new JadwalPeminjaman(Varian.aktif().kuotaLaptop);

        Peminjaman lama = pinjam(
            "lama", peminjam("P1"), ruang("R-2"), 9, 11
        );

        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        lama.ubahStatus(StatusPeminjaman.DIBATALKAN);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam(
            "baru", peminjam("P2"), ruang("R-2"), 9, 11
        );

        assertThatCode(() -> jadwal.ajukan(baru))
            .doesNotThrowAnyException();
    }
}

package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.TestSupport;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;

class BatasBentrokTest {

    @Test
    void selesaiBersamaanDenganMulaiBerikutnyaTidakBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);

        var peminjam = TestSupport.peminjam("P1");

        jadwal.tambah(
                pinjam("1", peminjam, TestSupport.ruang("R-1"), 9, 11)
        );

        var peminjamanBaru =
                pinjam("2", peminjam, TestSupport.ruang("R-1"), 11, 13);

        assertThat(jadwal.bentrok(peminjamanBaru)).isFalse();
    }
}

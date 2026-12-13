package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

class KeputusanMinggu10Test {

    @Test
    void membuatRuangDenganFactory() {
        Aset aset = AsetFactory.buat(JenisAset.RUANG, "R-10", "Ruang Komputer", "30");
        assertThat(aset).isInstanceOf(Ruang.class);
        assertThat(((Ruang) aset).getKapasitas()).isEqualTo(30);
    }

    @Test
    void membuatLaptopDenganFactory() {
        Aset aset = AsetFactory.buat(JenisAset.LAPTOP, "L-10", "Laptop Praktikum", "Core i5", "INV-010");
        assertThat(aset).isInstanceOf(Laptop.class);
        assertThat(((Laptop) aset).getNomorInventaris()).isEqualTo("INV-010");
    }

    @Test
    void membuatAlatLabDenganFactory() {
        Aset aset = AsetFactory.buat(JenisAset.ALAT_LAB, "A-10", "Alat Praktikum", "Lab Komputer", "TINGGI");
        assertThat(aset).isInstanceOf(AlatLab.class);
        assertThat(((AlatLab) aset).getTingkatRisiko()).isEqualTo(TingkatRisiko.TINGGI);
    }

    @Test
    void factoryMenolakJumlahAtributYangSalah() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-11", "Ruang"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMenggunakanAturanYangDiberikan() {
        Aset aset = new Ruang("R-12", "Ruang Tes", 20);
        LayananDenda layanan = new LayananDenda((dataAset, hari) -> 123L);
        assertThat(layanan.hitung(aset, 3)).isEqualTo(123L);
    }

    @Test
    void layananDendaMenolakAturanYangKosong() {
        assertThatThrownBy(() -> new LayananDenda(null))
            .isInstanceOf(IllegalArgumentException.class);
    }
}

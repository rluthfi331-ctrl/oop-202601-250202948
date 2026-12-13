
package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

public final class AsetFactory {

    private AsetFactory() {
    }

    public static Aset buat(
            JenisAset jenis,
            String kode,
            String nama,
            String... atribut) {

        if (jenis == null || atribut == null) {
            throw new IllegalArgumentException(
                "Jenis dan atribut tidak boleh null"
            );
        }

        try {
            switch (jenis) {
                case RUANG:
                    if (atribut.length != 1) {
                        throw new IllegalArgumentException(
                            "Ruang membutuhkan 1 atribut"
                        );
                    }
                    return new Ruang(
                        kode, nama, Integer.parseInt(atribut[0])
                    );

                case LAPTOP:
                    if (atribut.length != 2) {
                        throw new IllegalArgumentException(
                            "Laptop membutuhkan 2 atribut"
                        );
                    }
                    return new Laptop(
                        kode, nama, atribut[0], atribut[1]
                    );

                case ALAT_LAB:
                    if (atribut.length != 2) {
                        throw new IllegalArgumentException(
                            "Alat lab membutuhkan 2 atribut"
                        );
                    }
                    return new AlatLab(
                        kode, nama, atribut[0],
                        TingkatRisiko.valueOf(
                            atribut[1].trim().toUpperCase()
                        )
                    );

                default:
                    throw new IllegalArgumentException(
                        "Jenis aset tidak dikenal"
                    );
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Kapasitas ruang harus berupa angka", e
            );
        }
    }
}

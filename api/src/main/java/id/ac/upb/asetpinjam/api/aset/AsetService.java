
package id.ac.upb.asetpinjam.api.aset;

import java.util.List;

import org.springframework.stereotype.Service;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;

@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    public AsetResponse buat(AsetRequest permintaan) {

        if (permintaan.jenis() == null) {
            throw new IllegalArgumentException("Jenis aset harus dipilih");
        }

        if (repository.cariByKode(permintaan.kode()).isPresent()) {
            throw new AsetSudahAdaException(permintaan.kode());
        }

        Aset aset;

        switch (permintaan.jenis()) {
            case RUANG:
                if (permintaan.kapasitas() == null) {
                    throw new IllegalArgumentException(
                        "Kapasitas ruang harus diisi"
                    );
                }

                aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    String.valueOf(permintaan.kapasitas())
                );
                break;

            case LAPTOP:
                if (permintaan.spesifikasi() == null
                        || permintaan.spesifikasi().isBlank()) {
                    throw new IllegalArgumentException(
                        "Spesifikasi laptop tidak boleh kosong"
                    );
                }

                if (permintaan.nomorInventaris() == null
                        || permintaan.nomorInventaris().isBlank()) {
                    throw new IllegalArgumentException(
                        "Nomor inventaris tidak boleh kosong"
                    );
                }

                aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
                );
                break;

            case ALAT_LAB:
                if (permintaan.laboratorium() == null
                        || permintaan.laboratorium().isBlank()) {
                    throw new IllegalArgumentException(
                        "Laboratorium tidak boleh kosong"
                    );
                }

                if (permintaan.tingkatRisiko() == null
                        || permintaan.tingkatRisiko().isBlank()) {
                    throw new IllegalArgumentException(
                        "Tingkat risiko harus dipilih"
                    );
                }

                aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
                );
                break;

            default:
                throw new IllegalArgumentException(
                    "Jenis aset tidak dikenal"
                );
        }

        repository.simpan(aset);
        return AsetResponse.dari(aset);
    }

    public AsetResponse cari(String kode) {
        Aset aset = repository.cariByKode(kode)
            .orElseThrow(() ->
                new AsetTidakDitemukanException(kode)
            );

        return AsetResponse.dari(aset);
    }

    public List<AsetResponse> semua() {
        return repository.semua()
            .stream()
            .map(AsetResponse::dari)
            .toList();
    }

    public void hapus(String kode) {
        if (!repository.hapus(kode)) {
            throw new AsetTidakDitemukanException(kode);
        }
    }
}

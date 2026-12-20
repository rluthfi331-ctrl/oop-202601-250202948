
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
        Aset aset;

        switch (permintaan.jenis()) {
            case RUANG:
                aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    String.valueOf(permintaan.kapasitas())
                );
                break;

            case LAPTOP:
                aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
                );
                break;

            case ALAT_LAB:
                aset = AsetFactory.buat(
                    permintaan.jenis(),
                    permintaan.kode(),
                    permintaan.nama(),
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
                );
                break;

            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal");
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

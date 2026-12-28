package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.Aset;
import java.util.List;
import java.util.Optional;

public interface AsetRepository {

    void simpan(Aset aset);

    Optional<Aset> cariByKode(String kode);

    List<Aset> semua();

    void perbarui(Aset aset);

    boolean hapus(String kode);
}

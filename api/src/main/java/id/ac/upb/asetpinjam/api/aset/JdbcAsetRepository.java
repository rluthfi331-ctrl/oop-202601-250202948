package id.ac.upb.asetpinjam.api.aset;

import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import id.ac.upb.asetpinjam.dao.AsetDAO;
import id.ac.upb.asetpinjam.model.Aset;

@Repository
@Profile("jdbc")
public class JdbcAsetRepository implements AsetRepository {

    private final AsetDAO asetDAO;

    public JdbcAsetRepository(AsetDAO asetDAO) {
        this.asetDAO = asetDAO;
    }

    @Override
    public void simpan(Aset aset) {
        asetDAO.simpan(aset);
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        return asetDAO.cariByKode(kode);
    }

    @Override
    public List<Aset> semua() {
        return asetDAO.semua();
    }

    @Override
    public void perbarui(Aset aset) {
        asetDAO.perbarui(aset);
    }

    @Override
    public boolean hapus(String kode) {
        return asetDAO.hapus(kode);
    }
}
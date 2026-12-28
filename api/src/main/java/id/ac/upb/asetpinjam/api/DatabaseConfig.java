package id.ac.upb.asetpinjam.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import id.ac.upb.asetpinjam.api.aset.AsetRepository;
import id.ac.upb.asetpinjam.api.aset.InMemoryAsetRepository;
import id.ac.upb.asetpinjam.dao.AsetDAO;
import id.ac.upb.asetpinjam.dao.JdbcAsetDAO;
import id.ac.upb.asetpinjam.dao.JdbcPeminjamanDAO;
import id.ac.upb.asetpinjam.dao.Koneksi;
import id.ac.upb.asetpinjam.dao.PeminjamanDAO;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.LayananDenda;

@Configuration
public class DatabaseConfig {

    @Bean
    @Profile("!jdbc")
    public AsetRepository inMemoryAsetRepository() {
        return new InMemoryAsetRepository();
    }

    @Bean
    public AsetDAO asetDAO() {
        return new JdbcAsetDAO(Koneksi::baru);
    }

    @Bean
    public PeminjamanDAO peminjamanDAO(AsetDAO asetDAO) {
        return new JdbcPeminjamanDAO(Koneksi::baru, asetDAO);
    }

    @Bean
    public LayananDenda layananDenda() {
        return new LayananDenda(new DendaFlat());
    }
}

package id.ac.upb.asetpinjam.api;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;

import id.ac.upb.asetpinjam.dao.Koneksi;

@Tag("week14")
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("jdbc")
class Minggu14PeminjamanApiTest {

    private static final String KODE_ASET = "M14-R-01";

    @Autowired
    private MockMvc mvc;

    @BeforeEach
    void bersihkanDataSebelumTes() throws Exception {
        bersihkanData();
    }

    @AfterEach
    void bersihkanDataSesudahTes() throws Exception {
        bersihkanData();
    }

    private void bersihkanData() throws Exception {
        try (Connection koneksi = Koneksi.baru()) {
            try (PreparedStatement ps = koneksi.prepareStatement(
                    "DELETE FROM peminjaman WHERE aset_kode = ?")) {
                ps.setString(1, KODE_ASET);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = koneksi.prepareStatement(
                    "DELETE FROM aset WHERE kode = ?")) {
                ps.setString(1, KODE_ASET);
                ps.executeUpdate();
            }
        }
    }

    @Test
    void alurPeminjamanDariPengajuanSampaiPengembalian()
            throws Exception {

        // 1. Membuat aset.
        String jsonAset = """
            {
                "jenis": "RUANG",
                "kode": "%s",
                "nama": "Ruang Tes Minggu 14",
                "kapasitas": 80
            }
            """.formatted(KODE_ASET);

        mvc.perform(post("/api/aset")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonAset))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.kode").value(KODE_ASET))
            .andExpect(jsonPath("$.status").value("TERSEDIA"));

        // 2. Menyiapkan waktu peminjaman.
        LocalDateTime mulai = LocalDateTime.now()
            .plusDays(2)
            .withNano(0);

        LocalDateTime selesai = mulai.plusHours(1);

        String jsonPeminjaman = """
            {
                "peminjamId": "P-01",
                "namaPeminjam": "Peminjam Contoh",
                "kodeAset": "%s",
                "mulai": "%s",
                "selesai": "%s"
            }
            """.formatted(KODE_ASET, mulai, selesai);

        // 3. Mengajukan peminjaman.
        MvcResult hasilAjukan = mvc.perform(
                post("/api/peminjaman")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonPeminjaman))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.peminjamId").value("P-01"))
            .andExpect(jsonPath("$.kodeAset").value(KODE_ASET))
            .andExpect(jsonPath("$.status").value("DIAJUKAN"))
            .andReturn();

        String isiRespons = hasilAjukan
            .getResponse()
            .getContentAsString();

        String idPeminjaman = JsonPath.read(
            isiRespons,
            "$.id"
        ).toString();

        // 4. Mengambil data peminjaman berdasarkan ID.
        mvc.perform(get("/api/peminjaman/" + idPeminjaman))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(idPeminjaman))
            .andExpect(jsonPath("$.status").value("DIAJUKAN"));

        // 5. Menyetujui peminjaman.
        mvc.perform(post(
                "/api/peminjaman/" + idPeminjaman + "/setujui"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("DISETUJUI"));

        // 6. Mengubah status menjadi DIPINJAM.
        mvc.perform(post(
                "/api/peminjaman/" + idPeminjaman + "/pinjam"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("DIPINJAM"));

        // 7. Memastikan status aset ikut berubah.
        mvc.perform(get("/api/aset/" + KODE_ASET))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("DIPINJAM"));

        // 8. Mengembalikan aset.
        mvc.perform(post(
                "/api/peminjaman/" + idPeminjaman + "/kembalikan"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("DIKEMBALIKAN"))
            .andExpect(jsonPath("$.denda").value(0));

        // 9. Memastikan status aset kembali tersedia.
        mvc.perform(get("/api/aset/" + KODE_ASET))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("TERSEDIA"));

        // 10. Memastikan data peminjaman masih tersimpan.
        mvc.perform(get("/api/peminjaman/" + idPeminjaman))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("DIKEMBALIKAN"));
    }
}

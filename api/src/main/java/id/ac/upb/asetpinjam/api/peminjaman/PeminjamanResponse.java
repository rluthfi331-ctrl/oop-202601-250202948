package id.ac.upb.asetpinjam.api.peminjaman;

import java.time.LocalDateTime;

import id.ac.upb.asetpinjam.model.Peminjaman;

public record PeminjamanResponse(
    String id,
    String peminjamId,
    String namaPeminjam,
    String kodeAset,
    String namaAset,
    LocalDateTime mulai,
    LocalDateTime selesai,
    String status,
    long denda
) {
    public static PeminjamanResponse dari(Peminjaman p) {
        return dari(p, 0);
    }

    public static PeminjamanResponse dari(Peminjaman p, long denda) {
        return new PeminjamanResponse(
            p.getId(),
            p.getPeminjam().id(),
            p.getPeminjam().nama(),
            p.getAset().getKode(),
            p.getAset().getNama(),
            p.getMulai(),
            p.getSelesai(),
            p.getStatus().name(),
            denda
        );
    }
}

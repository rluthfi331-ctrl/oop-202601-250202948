package id.ac.upb.asetpinjam.api.peminjaman;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PeminjamanRequest(
    @NotBlank String peminjamId,
    @NotBlank String namaPeminjam,
    @NotBlank String kodeAset,
    @NotNull LocalDateTime mulai,
    @NotNull LocalDateTime selesai
) {}

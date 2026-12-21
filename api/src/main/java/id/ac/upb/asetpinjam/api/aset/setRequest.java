package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.JenisAset;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record setRequest(

        @NotNull(message = "Jenis aset harus dipilih")
        JenisAset jenis,

        @NotBlank(message = "Kode aset tidak boleh kosong")
        String kode,

        @NotBlank(message = "Nama aset tidak boleh kosong")
        String nama,

        @Min(value = 1, message = "Kapasitas ruang harus lebih dari 0")
        Integer kapasitas,

        String spesifikasi,

        String nomorInventaris,

        String laboratorium,

        String tingkatRisiko

) {
}
package id.ac.upb.asetpinjam.api.umum;

import java.util.List;

/** Pembungkus data generik untuk hasil yang dibagi ke beberapa halaman. */
public record Halaman<T>(
        List<T> data,
        int nomorHalaman,
        int ukuranHalaman,
        long totalData
) {
    public Halaman {
        data = List.copyOf(data);
    }
}

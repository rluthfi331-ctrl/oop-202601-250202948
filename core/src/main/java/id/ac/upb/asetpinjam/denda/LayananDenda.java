
package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 10: konteks pola Strategy.
 * Aturan denda diterima melalui konstruktor.
 */
public class LayananDenda {

    private final AturanDenda aturan;

    public LayananDenda(AturanDenda aturan) {
        if (aturan == null) {
            throw new IllegalArgumentException(
                "Aturan denda tidak boleh null"
            );
        }

        this.aturan = aturan;
    }

    public long hitung(Aset aset, int hariTerlambat) {
        return aturan.hitung(aset, hariTerlambat);
    }
}

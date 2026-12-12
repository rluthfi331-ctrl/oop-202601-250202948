
package id.ac.upb.asetpinjam.exception;

public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Kuota laptop untuk peminjam " + idPeminjam
                + " sudah habis. Batas kuota: " + kuota);
    }
}

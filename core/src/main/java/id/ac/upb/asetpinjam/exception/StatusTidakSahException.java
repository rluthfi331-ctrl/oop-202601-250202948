
package id.ac.upb.asetpinjam.exception;

public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException(String asal, String tujuan) {
        super("Perpindahan status tidak sah dari " + asal
                + " ke " + tujuan);
    }
}


package id.ac.upb.asetpinjam.api.error;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<KesalahanApi> tanganiTidakDitemukan(
            AsetTidakDitemukanException e) {

        KesalahanApi respons = new KesalahanApi(
            HttpStatus.NOT_FOUND.value(),
            e.getMessage(),
            Map.of()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(respons);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<KesalahanApi> tanganiArgumen(
            IllegalArgumentException e) {

        KesalahanApi respons = new KesalahanApi(
            HttpStatus.BAD_REQUEST.value(),
            e.getMessage(),
            Map.of()
        );

        return ResponseEntity
            .badRequest()
            .body(respons);
    }
}

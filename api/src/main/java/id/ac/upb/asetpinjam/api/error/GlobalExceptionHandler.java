package id.ac.upb.asetpinjam.api.error;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<KesalahanApi> tanganiValidasi(
            MethodArgumentNotValidException e) {

        Map<String, String> kesalahan = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error ->
            kesalahan.put(
                error.getField(),
                error.getDefaultMessage()
            )
        );

        KesalahanApi respons = new KesalahanApi(
            HttpStatus.BAD_REQUEST.value(),
            "Validasi input gagal",
            kesalahan
        );

        return ResponseEntity.badRequest().body(respons);
    }

    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<KesalahanApi> tanganiTidakDitemukan(
            AsetTidakDitemukanException e) {

        KesalahanApi respons = new KesalahanApi(
            HttpStatus.NOT_FOUND.value(),
            e.getMessage(),
            Map.of()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respons);
    }

    @ExceptionHandler(AsetSudahAdaException.class)
    public ResponseEntity<KesalahanApi> tanganiDuplikat(
            AsetSudahAdaException e) {

        KesalahanApi respons = new KesalahanApi(
            HttpStatus.CONFLICT.value(),
            e.getMessage(),
            Map.of()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(respons);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<KesalahanApi> tanganiArgumen(
            IllegalArgumentException e) {

        KesalahanApi respons = new KesalahanApi(
            HttpStatus.BAD_REQUEST.value(),
            e.getMessage(),
            Map.of()
        );

        return ResponseEntity.badRequest().body(respons);
    }
}
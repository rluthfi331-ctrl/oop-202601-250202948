package id.ac.upb.asetpinjam.api.peminjaman;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/peminjaman")
public class PeminjamanController {

    private final PeminjamanService service;

    public PeminjamanController(PeminjamanService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PeminjamanResponse ajukan(
            @Valid @RequestBody PeminjamanRequest request) {
        return service.ajukan(request);
    }

    @GetMapping
    public List<PeminjamanResponse> semua() {
        return service.semua();
    }

    @GetMapping("/{id}")
    public PeminjamanResponse cari(@PathVariable String id) {
        return service.cari(id);
    }

    @PostMapping("/{id}/setujui")
    public PeminjamanResponse setujui(@PathVariable String id) {
        return service.setujui(id);
    }

    @PostMapping("/{id}/pinjam")
    public PeminjamanResponse pinjam(@PathVariable String id) {
        return service.pinjam(id);
    }

    @PostMapping("/{id}/kembalikan")
    public PeminjamanResponse kembalikan(@PathVariable String id) {
        return service.kembalikan(id);
    }
}

package ui.ft.ccit.faculty.transaksi.Pelanggan;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pelanggan")
public class PelangganController {

    private final PelangganService service;

    public PelangganController(PelangganService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pelanggan> getAll() {
        return service.findAll();
    }

    @PostMapping
    public Pelanggan create(@RequestBody Pelanggan pelanggan) {
        return service.save(pelanggan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @GetMapping("/search")
    public List<Pelanggan> search(@RequestParam String nama) {
        return service.searchByNama(nama);
    }
}

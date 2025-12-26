package ui.ft.ccit.faculty.transaksi.pemasok;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pemasok")
public class PemasokController {

    private final PemasokService service;

    public PemasokController(PemasokService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pemasok> getAll() {
        return service.findAll();
    }

    @PostMapping
    public Pemasok create(@RequestBody Pemasok pemasok) {
        return service.save(pemasok);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @GetMapping("/search")
    public List<Pemasok> search(@RequestParam String nama) {
        return service.searchByNama(nama);
    }
}

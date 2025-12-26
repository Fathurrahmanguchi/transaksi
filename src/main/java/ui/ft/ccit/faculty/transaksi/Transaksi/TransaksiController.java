package ui.ft.ccit.faculty.transaksi.Transaksi;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transaksi")
public class TransaksiController {

    private final TransaksiService service;

    public TransaksiController(TransaksiService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transaksi> getAll() {
        return service.findAll();
    }

    @PostMapping
    public Transaksi create(@RequestBody Transaksi transaksi) {
        return service.save(transaksi);
    }
}

package ui.ft.ccit.faculty.transaksi.Karyawan;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/karyawan")
public class KaryawanController {

    private final KaryawanService karyawanService;

    public KaryawanController(KaryawanService karyawanService) {
        this.karyawanService = karyawanService;
    }

    @GetMapping
    public List<Karyawan> getAll() {
        return karyawanService.findAll();
    }

    @PostMapping
    public Karyawan create(@RequestBody Karyawan karyawan) {
        return karyawanService.save(karyawan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        karyawanService.deleteById(id);
    }
}

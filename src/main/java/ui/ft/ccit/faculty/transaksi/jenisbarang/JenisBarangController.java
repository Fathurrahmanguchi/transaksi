package ui.ft.ccit.faculty.transaksi.jenisbarang;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class JenisBarangController {

    private final JenisBarangService service;
    
    public JenisBarangController(JenisBarangService service) {
        this.service =service;
    }

    // GET list semua barang
    @GetMapping
    public List<JenisBarang> list() {
        return service.getAll();
    }

    // POST - create barang baru
    @PostMapping
    public JenisBarang create(@RequestBody JenisBarang jenisbarang) {
        return service.save(jenisbarang);
    }

    @PutMapping("/{id}")
public JenisBarang update(@PathVariable Byte id, @RequestBody JenisBarang jenisBarang) {
    return service.update(id, jenisBarang);
    }

@DeleteMapping("/{id}")
public void delete(@PathVariable Byte id) {
    service.delete(id);
    }

}

package ui.ft.ccit.faculty.transaksi.Pelanggan;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PelangganService {

    private final PelangganRepository repository;

    public PelangganService(PelangganRepository repository) {
        this.repository = repository;
    }

    public List<Pelanggan> findAll() {
        return repository.findAll();
    }

    public Pelanggan save(Pelanggan pelanggan) {
        return repository.save(pelanggan);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public List<Pelanggan> searchByNama(String keyword) {
        return repository.findByNamaContainingIgnoreCase(keyword);
    }
}

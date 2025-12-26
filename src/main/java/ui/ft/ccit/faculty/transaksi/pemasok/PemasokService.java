package ui.ft.ccit.faculty.transaksi.pemasok;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PemasokService {

    private final PemasokRepository repository;

    public PemasokService(PemasokRepository repository) {
        this.repository = repository;
    }

    public List<Pemasok> findAll() {
        return repository.findAll();
    }

    public Pemasok save(Pemasok pemasok) {
        return repository.save(pemasok);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public List<Pemasok> searchByNama(String keyword) {
        return repository.findByNamaPemasokContainingIgnoreCase(keyword);
    }
}

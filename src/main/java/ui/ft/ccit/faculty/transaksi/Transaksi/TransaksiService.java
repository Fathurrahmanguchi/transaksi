package ui.ft.ccit.faculty.transaksi.Transaksi;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransaksiService {

    private final TransaksiRepository transaksiRepository;

    public TransaksiService(TransaksiRepository transaksiRepository) {
        this.transaksiRepository = transaksiRepository;
    }

    public List<Transaksi> findAll() {
        return transaksiRepository.findAll();
    }

    public Transaksi save(Transaksi transaksi) {
        return transaksiRepository.save(transaksi);
    }
}

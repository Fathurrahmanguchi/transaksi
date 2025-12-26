package ui.ft.ccit.faculty.transaksi.Detail_Transaksi;

import org.springframework.stereotype.Service;

@Service
public class DetailTransaksiService {

    private final DetailTransaksiRepository repository;

    public DetailTransaksiService(DetailTransaksiRepository repository) {
        this.repository = repository;
    }

    public DetailTransaksi save(DetailTransaksi detail) {
        return repository.save(detail);
    }
}

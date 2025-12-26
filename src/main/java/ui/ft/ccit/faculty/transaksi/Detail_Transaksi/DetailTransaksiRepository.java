package ui.ft.ccit.faculty.transaksi.Detail_Transaksi;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailTransaksiRepository
        extends JpaRepository<DetailTransaksiController, DetailTransaksiId> {

    DetailTransaksi save(DetailTransaksi detail);
}

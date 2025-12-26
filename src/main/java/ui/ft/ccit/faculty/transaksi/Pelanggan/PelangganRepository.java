package ui.ft.ccit.faculty.transaksi.Pelanggan;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PelangganRepository extends JpaRepository<Pelanggan, String> {

    List<Pelanggan> findByNamaContainingIgnoreCase(String keyword);
}

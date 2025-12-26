package ui.ft.ccit.faculty.transaksi.Karyawan;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KaryawanService {

    private final KaryawanRepository karyawanRepository;

    public KaryawanService(KaryawanRepository karyawanRepository) {
        this.karyawanRepository = karyawanRepository;
    }

    public List<Karyawan> findAll() {
        return karyawanRepository.findAll();
    }

    public Karyawan save(Karyawan karyawan) {
        return karyawanRepository.save(karyawan);
    }

    public void deleteById(String id) {
        karyawanRepository.deleteById(id);
    }
}

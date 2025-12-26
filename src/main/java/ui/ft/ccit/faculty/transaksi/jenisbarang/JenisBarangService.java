package ui.ft.ccit.faculty.transaksi.jenisbarang;

import java.util.List;

import ui.ft.ccit.faculty.transaksi.DataAlreadyExistsException;
import ui.ft.ccit.faculty.transaksi.DataNotFoundException;

public class JenisBarangService {
    private final JenisBarangRepository jenisBarangRepository;
    
    public JenisBarangService(JenisBarangRepository jb) {
        this.jenisBarangRepository = jb;
    }
    
    public List<JenisBarang> getAll() {
        return jenisBarangRepository.findAll();
    }

    // CREATE
    public JenisBarang save(JenisBarang jenisbarang) {
        if (jenisbarang.getIdJenisBarang() == null) {
            throw new IllegalArgumentException("idjenisbarang wajib diisi");
        }

        if (jenisBarangRepository.existsById(jenisbarang.getIdJenisBarang())) {
            throw new DataAlreadyExistsException("JenisBarang", jenisbarang.getIdJenisBarang().toString());
        }

        return jenisBarangRepository.save(jenisbarang);
    }

    // UPDATE
    public JenisBarang update(Byte id, JenisBarang updated) {
        JenisBarang existing = jenisBarangRepository.findById(id)
            .orElseThrow(() -> new DataNotFoundException("JenisBarang", id.toString()));

        existing.setNamaJenis(updated.getNamaJenis());

        return jenisBarangRepository.save(existing);
    }

    // DELETE
    public void delete(Byte id) {
        if (!jenisBarangRepository.existsById(id)) {
            throw new DataNotFoundException("JenisBarang", id.toString());
        }
        jenisBarangRepository.deleteById(id);
    }

}

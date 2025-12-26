package ui.ft.ccit.faculty.transaksi.Detail_Transaksi;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/detail-transaksi")
public class DetailTransaksiController {

    private final DetailTransaksiService service;

    public DetailTransaksiController(DetailTransaksiService service) {
        this.service = service;
    }

    @PostMapping
    public DetailTransaksi create(@RequestBody DetailTransaksi detail) {
        return service.save(detail);
    }
}

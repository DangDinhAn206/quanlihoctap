package com.study.manager.controller;

import com.study.manager.entity.LichHoc;
import com.study.manager.repository.LichHocRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/lich-hoc")
public class LichHocController {

    private final LichHocRepository lichHocRepo;

    public LichHocController(LichHocRepository lichHocRepo) {
        this.lichHocRepo = lichHocRepo;
    }

    @GetMapping
    public List<LichHoc> getAll() {
        return lichHocRepo.findAll();
    }

    // Lấy lịch học hôm nay (Thứ 2 = 2 ... Chủ nhật = 8)
    @GetMapping("/sap-toi")
    public List<LichHoc> getSapToi() {
        DayOfWeek dow = LocalDate.now().getDayOfWeek();
        int thuVN = (dow == DayOfWeek.SUNDAY) ? 8 : dow.getValue() + 1;
        return lichHocRepo.findAll().stream()
                .filter(l -> l.getThuTrongTuan() != null && l.getThuTrongTuan() == thuVN)
                .toList();
    }

    @PostMapping
    public LichHoc create(@RequestBody LichHoc lichHoc) {
        lichHoc.setId(null);
        if (lichHoc.getTuan() == null) {
            lichHoc.setTuan(1);
        }
        return lichHocRepo.save(lichHoc);
    }

    // Sao chép toàn bộ lịch học từ tuần này sang tuần khác
    @PostMapping("/copy-week")
    public List<LichHoc> copyWeek(@RequestParam Integer fromWeek, @RequestParam Integer toWeek) {
        List<LichHoc> source = lichHocRepo.findAll().stream()
                .filter(l -> fromWeek.equals(l.getTuan()))
                .toList();

        List<LichHoc> copies = source.stream().map(old -> {
            LichHoc n = new LichHoc();
            n.setTenMon(old.getTenMon());
            n.setGiangVien(old.getGiangVien());
            n.setPhongHoc(old.getPhongHoc());
            n.setThuTrongTuan(old.getThuTrongTuan());
            n.setGioBatDau(old.getGioBatDau());
            n.setGioKetThuc(old.getGioKetThuc());
            n.setTuan(toWeek);
            return n;
        }).toList();

        return lichHocRepo.saveAll(copies);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LichHoc> update(@PathVariable Long id, @RequestBody LichHoc data) {
        return lichHocRepo.findById(id)
                .map(l -> {
                    l.setTenMon(data.getTenMon());
                    l.setGiangVien(data.getGiangVien());
                    l.setPhongHoc(data.getPhongHoc());
                    l.setThuTrongTuan(data.getThuTrongTuan());
                    l.setGioBatDau(data.getGioBatDau());
                    l.setGioKetThuc(data.getGioKetThuc());
                    l.setTuan(data.getTuan() != null ? data.getTuan() : 1);
                    return ResponseEntity.ok(lichHocRepo.save(l));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!lichHocRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        lichHocRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
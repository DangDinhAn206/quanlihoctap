package com.study.manager.controller;

import com.study.manager.entity.MonHoc;
import com.study.manager.repository.MonHocRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mon-hoc")
public class MonHocController {

    private final MonHocRepository monHocRepo;

    public MonHocController(MonHocRepository monHocRepo) {
        this.monHocRepo = monHocRepo;
    }

    @GetMapping
    public List<MonHoc> getAll() {
        return monHocRepo.findAllByOrderByHkAscTenAsc();
    }

    @PostMapping
    public MonHoc create(@RequestBody MonHoc mh) {
        mh.setId(null);
        return monHocRepo.save(mh);
    }

    // Dùng để nạp hàng loạt môn học mặc định (HK1 -> HK9) khi DB còn trống
    @PostMapping("/bulk")
    public List<MonHoc> createBulk(@RequestBody List<MonHoc> list) {
        list.forEach(m -> m.setId(null));
        return monHocRepo.saveAll(list);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MonHoc> update(@PathVariable Long id, @RequestBody MonHoc data) {
        return monHocRepo.findById(id)
                .map(m -> {
                    m.setMa(data.getMa());
                    m.setTen(data.getTen());
                    m.setHk(data.getHk());
                    m.setTc(data.getTc());
                    m.setLoai(data.getLoai());
                    m.setDat(data.getDat());
                    m.setGv(data.getGv());
                    m.setEmail(data.getEmail());
                    m.setSdt(data.getSdt());
                    return ResponseEntity.ok(monHocRepo.save(m));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!monHocRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        monHocRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
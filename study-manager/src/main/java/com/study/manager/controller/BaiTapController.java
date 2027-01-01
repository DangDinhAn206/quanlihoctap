package com.study.manager.controller;

import com.study.manager.entity.BaiTap;
import com.study.manager.entity.LichHoc;
import com.study.manager.repository.BaiTapRepository;
import com.study.manager.repository.LichHocRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bai-tap")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class BaiTapController {

    private final BaiTapRepository baiTapRepo;
    private final LichHocRepository lichHocRepo;

    @GetMapping
    public List<BaiTap> getAll(@RequestParam(required = false) Long lichHocId) {
        if (lichHocId != null) {
            return baiTapRepo.findByLichHocIdOrderByHanNopAsc(lichHocId);
        }
        return baiTapRepo.findAllByOrderByHanNopAsc();
    }

    @GetMapping("/sap-het-han")
    public List<BaiTap> getSapHetHan() {
        LocalDateTime now = LocalDateTime.now();
        return baiTapRepo.findByHoanThanhFalseAndHanNopBetweenOrderByHanNopAsc(
                now, now.plusDays(3));
    }

    @PostMapping
    public ResponseEntity<BaiTap> create(@RequestBody BaiTapReq req) {
        LichHoc lh = lichHocRepo.findById(req.lichHocId()).orElse(null);
        if (lh == null) return ResponseEntity.badRequest().build();

        BaiTap bt = new BaiTap();
        bt.setLichHoc(lh);
        bt.setTieuDe(req.tieuDe());
        bt.setMoTa(req.moTa());
        bt.setHanNop(req.hanNop());
        bt.setHoanThanh(Boolean.TRUE.equals(req.hoanThanh()));
        return ResponseEntity.ok(baiTapRepo.save(bt));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaiTap> update(@PathVariable Long id, @RequestBody BaiTapReq req) {
        return baiTapRepo.findById(id).map(bt -> {
            if (req.lichHocId() != null) {
                lichHocRepo.findById(req.lichHocId()).ifPresent(bt::setLichHoc);
            }
            bt.setTieuDe(req.tieuDe());
            bt.setMoTa(req.moTa());
            bt.setHanNop(req.hanNop());
            if (req.hoanThanh() != null) bt.setHoanThanh(req.hoanThanh());
            return ResponseEntity.ok(baiTapRepo.save(bt));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!baiTapRepo.existsById(id)) return ResponseEntity.notFound().build();
        baiTapRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public record BaiTapReq(Long lichHocId, String tieuDe, String moTa,
                            LocalDateTime hanNop, Boolean hoanThanh) {}
}

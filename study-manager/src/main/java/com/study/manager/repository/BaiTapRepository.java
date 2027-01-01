package com.study.manager.repository;

import com.study.manager.entity.BaiTap;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface BaiTapRepository extends JpaRepository<BaiTap, Long> {
    List<BaiTap> findByLichHocIdOrderByHanNopAsc(Long lichHocId);
    List<BaiTap> findAllByOrderByHanNopAsc();
    List<BaiTap> findByHoanThanhFalseAndHanNopBetweenOrderByHanNopAsc(
            LocalDateTime start, LocalDateTime end);
}

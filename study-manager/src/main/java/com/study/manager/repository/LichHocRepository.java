package com.study.manager.repository;

import com.study.manager.entity.LichHoc;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LichHocRepository extends JpaRepository<LichHoc, Long> {
    List<LichHoc> findAllByOrderByThuTrongTuanAscGioBatDauAsc();
}

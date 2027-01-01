package com.study.manager.repository;

import com.study.manager.entity.MonHoc;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MonHocRepository extends JpaRepository<MonHoc, Long> {
    List<MonHoc> findAllByOrderByHkAscTenAsc();
}
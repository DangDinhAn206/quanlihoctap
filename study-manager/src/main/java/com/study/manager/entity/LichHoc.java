package com.study.manager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "lich_hoc")
@Data
public class LichHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_mon", nullable = false)
    private String tenMon;

    @Column(name = "giang_vien")
    private String giangVien;

    @Column(name = "phong_hoc")
    private String phongHoc;

    @Column(name = "thu_trong_tuan", nullable = false)
    private Integer thuTrongTuan; // 2 -> 8

    @Column(name = "gio_bat_dau", nullable = false)
    private LocalTime gioBatDau;

    @Column(name = "gio_ket_thuc", nullable = false)
    private LocalTime gioKetThuc;
    @Column(nullable = false)
    private Integer tuan = 1; // Mặc định Tuần 1

    public Integer getTuan() {
        return tuan;
    }

    public void setTuan(Integer tuan) {
        this.tuan = tuan;
    }

    @OneToMany(mappedBy = "lichHoc", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<BaiTap> danhSachBaiTap;
}

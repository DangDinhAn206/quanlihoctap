package com.study.manager.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "bai_tap")
@Data
public class BaiTap {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lich_hoc_id", nullable = false)
    private LichHoc lichHoc;

    @Column(name = "tieu_de", nullable = false)
    private String tieuDe;

    @Column(name = "mo_ta")
    private String moTa;

    @Column(name = "han_nop", nullable = false)
    private LocalDateTime hanNop;

    @Column(name = "hoan_thanh", nullable = false)
    private Boolean hoanThanh = false;
}

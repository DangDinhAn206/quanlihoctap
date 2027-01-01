package com.study.manager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "mon_hoc")
public class MonHoc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30)
    private String ma;

    @Column(nullable = false, columnDefinition = "NVARCHAR(200)")
    private String ten;

    private Integer hk;
    private Integer tc;

    @Column(columnDefinition = "NVARCHAR(50)")
    private String loai;

    private Boolean dat = false;

    @Column(columnDefinition = "NVARCHAR(150)")
    private String gv;

    @Column(length = 150)
    private String email;

    @Column(length = 30)
    private String sdt;

    public MonHoc() {
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public Integer getHk() {
        return hk;
    }

    public void setHk(Integer hk) {
        this.hk = hk;
    }

    public Integer getTc() {
        return tc;
    }

    public void setTc(Integer tc) {
        this.tc = tc;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public Boolean getDat() {
        return dat;
    }

    public void setDat(Boolean dat) {
        this.dat = dat;
    }

    public String getGv() {
        return gv;
    }

    public void setGv(String gv) {
        this.gv = gv;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
}
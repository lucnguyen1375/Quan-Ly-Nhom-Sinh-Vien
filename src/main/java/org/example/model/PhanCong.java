package org.example.model;

public class PhanCong {
    private int maPhanCong;
    private int maSV;
    private int maBaiTap;
    private int soNgayThamGia;
    private String viTriCongViec;

    // Additional fields for display
    private String tenSinhVien;
    private String tenBaiTap;

    public PhanCong() {
    }

    public PhanCong(int maPhanCong, int maSV, int maBaiTap, int soNgayThamGia, String viTriCongViec) {
        this.maPhanCong = maPhanCong;
        this.maSV = maSV;
        this.maBaiTap = maBaiTap;
        this.soNgayThamGia = soNgayThamGia;
        this.viTriCongViec = viTriCongViec;
    }

    public int getMaPhanCong() {
        return maPhanCong;
    }

    public void setMaPhanCong(int maPhanCong) {
        this.maPhanCong = maPhanCong;
    }

    public int getMaSV() {
        return maSV;
    }

    public void setMaSV(int maSV) {
        this.maSV = maSV;
    }

    public int getMaBaiTap() {
        return maBaiTap;
    }

    public void setMaBaiTap(int maBaiTap) {
        this.maBaiTap = maBaiTap;
    }

    public int getSoNgayThamGia() {
        return soNgayThamGia;
    }

    public void setSoNgayThamGia(int soNgayThamGia) {
        this.soNgayThamGia = soNgayThamGia;
    }

    public String getViTriCongViec() {
        return viTriCongViec;
    }

    public void setViTriCongViec(String viTriCongViec) {
        this.viTriCongViec = viTriCongViec;
    }

    public String getTenSinhVien() {
        return tenSinhVien;
    }

    public void setTenSinhVien(String tenSinhVien) {
        this.tenSinhVien = tenSinhVien;
    }

    public String getTenBaiTap() {
        return tenBaiTap;
    }

    public void setTenBaiTap(String tenBaiTap) {
        this.tenBaiTap = tenBaiTap;
    }
}


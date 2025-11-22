package org.example.model;

public class BaiTapNhom {
    private int maBaiTap;
    private String tenBaiTap;
    private String kieuBaiTap; // BT nhỏ, BT lớn, BT chuyên đề
    private int tongThoiGian; // số ngày

    public BaiTapNhom() {
    }

    public BaiTapNhom(int maBaiTap, String tenBaiTap, String kieuBaiTap, int tongThoiGian) {
        this.maBaiTap = maBaiTap;
        this.tenBaiTap = tenBaiTap;
        this.kieuBaiTap = kieuBaiTap;
        this.tongThoiGian = tongThoiGian;
    }

    public int getMaBaiTap() {
        return maBaiTap;
    }

    public void setMaBaiTap(int maBaiTap) {
        this.maBaiTap = maBaiTap;
    }

    public String getTenBaiTap() {
        return tenBaiTap;
    }

    public void setTenBaiTap(String tenBaiTap) {
        this.tenBaiTap = tenBaiTap;
    }

    public String getKieuBaiTap() {
        return kieuBaiTap;
    }

    public void setKieuBaiTap(String kieuBaiTap) {
        this.kieuBaiTap = kieuBaiTap;
    }

    public int getTongThoiGian() {
        return tongThoiGian;
    }

    public void setTongThoiGian(int tongThoiGian) {
        this.tongThoiGian = tongThoiGian;
    }

    @Override
    public String toString() {
        return tenBaiTap;
    }
}


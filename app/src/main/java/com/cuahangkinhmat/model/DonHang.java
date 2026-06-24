package com.cuahangkinhmat.model;

public class DonHang {
    private int maDonHang;
    private int maNguoiDung;
    private String ngayDat;
    private double tongTien;
    private String trangThai;
    private String diaChiGiao;

    public DonHang() {
    }

    public DonHang(int maDonHang, int maNguoiDung, String ngayDat, 
                   double tongTien, String trangThai, String diaChiGiao) {
        this.maDonHang = maDonHang;
        this.maNguoiDung = maNguoiDung;
        this.ngayDat = ngayDat;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
        this.diaChiGiao = diaChiGiao;
    }

    public int getMaDonHang() {
        return maDonHang;
    }

    public void setMaDonHang(int maDonHang) {
        this.maDonHang = maDonHang;
    }

    public int getMaNguoiDung() {
        return maNguoiDung;
    }

    public void setMaNguoiDung(int maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }

    public String getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(String ngayDat) {
        this.ngayDat = ngayDat;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getDiaChiGiao() {
        return diaChiGiao;
    }

    public void setDiaChiGiao(String diaChiGiao) {
        this.diaChiGiao = diaChiGiao;
    }
}

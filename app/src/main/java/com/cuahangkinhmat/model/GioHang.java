package com.cuahangkinhmat.model;

public class GioHang {
    private int maGioHang;
    private int maNguoiDung;
    private int maSanPham;
    private int soLuong;
    private SanPham sanPham;

    public GioHang() {
    }

    public GioHang(int maGioHang, int maNguoiDung, int maSanPham, int soLuong) {
        this.maGioHang = maGioHang;
        this.maNguoiDung = maNguoiDung;
        this.maSanPham = maSanPham;
        this.soLuong = soLuong;
    }

    public int getMaGioHang() {
        return maGioHang;
    }

    public void setMaGioHang(int maGioHang) {
        this.maGioHang = maGioHang;
    }

    public int getMaNguoiDung() {
        return maNguoiDung;
    }

    public void setMaNguoiDung(int maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }

    public int getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(int maSanPham) {
        this.maSanPham = maSanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public double tinhThanhTien() {
        if (sanPham != null) {
            return sanPham.getGia() * soLuong;
        }
        return 0;
    }
}

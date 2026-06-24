package com.cuahangkinhmat.model;

public class SanPham {
    private int maSanPham;
    private String tenSanPham;
    private String moTa;
    private double gia;
    private int soLuongTon;
    private String thuongHieu;
    private String loaiKinh;
    private String hinhAnh;

    public SanPham() {
    }

    public SanPham(int maSanPham, String tenSanPham, String moTa, double gia, 
                   int soLuongTon, String thuongHieu, String loaiKinh, String hinhAnh) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.moTa = moTa;
        this.gia = gia;
        this.soLuongTon = soLuongTon;
        this.thuongHieu = thuongHieu;
        this.loaiKinh = loaiKinh;
        this.hinhAnh = hinhAnh;
    }

    public int getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(int maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public String getThuongHieu() {
        return thuongHieu;
    }

    public void setThuongHieu(String thuongHieu) {
        this.thuongHieu = thuongHieu;
    }

    public String getLoaiKinh() {
        return loaiKinh;
    }

    public void setLoaiKinh(String loaiKinh) {
        this.loaiKinh = loaiKinh;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }
}

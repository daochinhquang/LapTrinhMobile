package com.cuahangkinhmat.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    
    private static final String TEN_DATABASE = "CuaHangKinhMat.db";
    private static final int PHIEN_BAN = 2;
    
    // Bảng Người Dùng
    public static final String BANG_NGUOI_DUNG = "NguoiDung";
    public static final String COT_MA_NGUOI_DUNG = "maNguoiDung";
    public static final String COT_TEN_DANG_NHAP = "tenDangNhap";
    public static final String COT_MAT_KHAU = "matKhau";
    public static final String COT_HO_TEN = "hoTen";
    public static final String COT_EMAIL = "email";
    public static final String COT_SO_DIEN_THOAI = "soDienThoai";
    public static final String COT_DIA_CHI = "diaChi";
    public static final String COT_LOAI_TAI_KHOAN = "loaiTaiKhoan"; // "admin" hoặc "nguoidung"
    
    // Bảng Sản Phẩm
    public static final String BANG_SAN_PHAM = "SanPham";
    public static final String COT_MA_SAN_PHAM = "maSanPham";
    public static final String COT_TEN_SAN_PHAM = "tenSanPham";
    public static final String COT_MO_TA = "moTa";
    public static final String COT_GIA = "gia";
    public static final String COT_SO_LUONG_TON = "soLuongTon";
    public static final String COT_THUONG_HIEU = "thuongHieu";
    public static final String COT_LOAI_KINH = "loaiKinh"; // "kinh can", "kinh ram", "kinh thoi trang"
    public static final String COT_HINH_ANH = "hinhAnh";
    
    // Bảng Đơn Hàng
    public static final String BANG_DON_HANG = "DonHang";
    public static final String COT_MA_DON_HANG = "maDonHang";
    public static final String COT_MA_NGUOI_DUNG_DH = "maNguoiDung";
    public static final String COT_NGAY_DAT = "ngayDat";
    public static final String COT_TONG_TIEN = "tongTien";
    public static final String COT_TRANG_THAI = "trangThai"; // "cho xac nhan", "dang giao", "hoan thanh", "huy"
    public static final String COT_DIA_CHI_GIAO = "diaChiGiao";
    
    // Bảng Chi Tiết Đơn Hàng
    public static final String BANG_CHI_TIET_DON_HANG = "ChiTietDonHang";
    public static final String COT_MA_CHI_TIET = "maChiTiet";
    public static final String COT_MA_DON_HANG_CT = "maDonHang";
    public static final String COT_MA_SAN_PHAM_CT = "maSanPham";
    public static final String COT_SO_LUONG = "soLuong";
    public static final String COT_DON_GIA = "donGia";
    
    // Bảng Giỏ Hàng
    public static final String BANG_GIO_HANG = "GioHang";
    public static final String COT_MA_GIO_HANG = "maGioHang";
    public static final String COT_MA_NGUOI_DUNG_GH = "maNguoiDung";
    public static final String COT_MA_SAN_PHAM_GH = "maSanPham";
    public static final String COT_SO_LUONG_GH = "soLuong";

    public DatabaseHelper(Context context) {
        super(context, TEN_DATABASE, null, PHIEN_BAN);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        taoBangNguoiDung(db);
        taoBangSanPham(db);
        taoBangDonHang(db);
        taoBangChiTietDonHang(db);
        taoBangGioHang(db);
        themTaiKhoanAdminMacDinh(db);
        themDuLieuMauSanPham(db);
    }

    private void taoBangNguoiDung(SQLiteDatabase db) {
        String taoBangNguoiDung = "CREATE TABLE " + BANG_NGUOI_DUNG + " (" +
                COT_MA_NGUOI_DUNG + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COT_TEN_DANG_NHAP + " TEXT UNIQUE NOT NULL, " +
                COT_MAT_KHAU + " TEXT NOT NULL, " +
                COT_HO_TEN + " TEXT NOT NULL, " +
                COT_EMAIL + " TEXT, " +
                COT_SO_DIEN_THOAI + " TEXT, " +
                COT_DIA_CHI + " TEXT, " +
                COT_LOAI_TAI_KHOAN + " TEXT DEFAULT 'nguoidung')";
        db.execSQL(taoBangNguoiDung);
    }

    private void taoBangSanPham(SQLiteDatabase db) {
        String taoBangSanPham = "CREATE TABLE " + BANG_SAN_PHAM + " (" +
                COT_MA_SAN_PHAM + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COT_TEN_SAN_PHAM + " TEXT NOT NULL, " +
                COT_MO_TA + " TEXT, " +
                COT_GIA + " REAL NOT NULL, " +
                COT_SO_LUONG_TON + " INTEGER DEFAULT 0, " +
                COT_THUONG_HIEU + " TEXT, " +
                COT_LOAI_KINH + " TEXT, " +
                COT_HINH_ANH + " TEXT)";
        db.execSQL(taoBangSanPham);
    }

    private void taoBangDonHang(SQLiteDatabase db) {
        String taoBangDonHang = "CREATE TABLE " + BANG_DON_HANG + " (" +
                COT_MA_DON_HANG + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COT_MA_NGUOI_DUNG_DH + " INTEGER NOT NULL, " +
                COT_NGAY_DAT + " TEXT NOT NULL, " +
                COT_TONG_TIEN + " REAL NOT NULL, " +
                COT_TRANG_THAI + " TEXT DEFAULT 'cho xac nhan', " +
                COT_DIA_CHI_GIAO + " TEXT, " +
                "FOREIGN KEY(" + COT_MA_NGUOI_DUNG_DH + ") REFERENCES " +
                BANG_NGUOI_DUNG + "(" + COT_MA_NGUOI_DUNG + "))";
        db.execSQL(taoBangDonHang);
    }

    private void taoBangChiTietDonHang(SQLiteDatabase db) {
        String taoBangChiTietDonHang = "CREATE TABLE " + BANG_CHI_TIET_DON_HANG + " (" +
                COT_MA_CHI_TIET + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COT_MA_DON_HANG_CT + " INTEGER NOT NULL, " +
                COT_MA_SAN_PHAM_CT + " INTEGER NOT NULL, " +
                COT_SO_LUONG + " INTEGER NOT NULL, " +
                COT_DON_GIA + " REAL NOT NULL, " +
                "FOREIGN KEY(" + COT_MA_DON_HANG_CT + ") REFERENCES " +
                BANG_DON_HANG + "(" + COT_MA_DON_HANG + "), " +
                "FOREIGN KEY(" + COT_MA_SAN_PHAM_CT + ") REFERENCES " +
                BANG_SAN_PHAM + "(" + COT_MA_SAN_PHAM + "))";
        db.execSQL(taoBangChiTietDonHang);
    }

    private void taoBangGioHang(SQLiteDatabase db) {
        String taoBangGioHang = "CREATE TABLE " + BANG_GIO_HANG + " (" +
                COT_MA_GIO_HANG + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COT_MA_NGUOI_DUNG_GH + " INTEGER NOT NULL, " +
                COT_MA_SAN_PHAM_GH + " INTEGER NOT NULL, " +
                COT_SO_LUONG_GH + " INTEGER NOT NULL, " +
                "FOREIGN KEY(" + COT_MA_NGUOI_DUNG_GH + ") REFERENCES " +
                BANG_NGUOI_DUNG + "(" + COT_MA_NGUOI_DUNG + "), " +
                "FOREIGN KEY(" + COT_MA_SAN_PHAM_GH + ") REFERENCES " +
                BANG_SAN_PHAM + "(" + COT_MA_SAN_PHAM + "))";
        db.execSQL(taoBangGioHang);
    }

    private void themTaiKhoanAdminMacDinh(SQLiteDatabase db) {
        String themAdmin = "INSERT INTO " + BANG_NGUOI_DUNG +
                " (" + COT_TEN_DANG_NHAP + ", " + COT_MAT_KHAU + ", " +
                COT_HO_TEN + ", " + COT_EMAIL + ", " + COT_LOAI_TAI_KHOAN + ") VALUES " +
                "('admin', 'admin123', 'Quản Trị Viên', 'admin@cuahangkinhmat.com', 'admin')";
        db.execSQL(themAdmin);
    }

    private void themDuLieuMauSanPham(SQLiteDatabase db) {
        themDuLieuMauGongKinhCan(db);
        themDuLieuMauTrongKinh(db);
        themDuLieuMauKinhRam(db);
        themDuLieuMauTrongDoiMau(db);
        themDuLieuMauKhuyenMai(db);
    }

    private void themDuLieuMauGongKinhCan(SQLiteDatabase db) {
        themDuLieuMau(db, "Gọng Kính Cận Titan Nhẹ", "Gọng kính titan siêu nhẹ, chống gỉ, phù hợp đeo cả ngày", 450000, 25, "Titan", "Gọng Kính Cận");
        themDuLieuMau(db, "Gọng Kính Cận Nhựa TR90", "Chất liệu TR90 dẻo dai, không gây dị ứng", 350000, 30, "TR90", "Gọng Kính Cận");
        themDuLieuMau(db, "Gọng Kính Cận Kim Loại", "Gọng kim loại cao cấp, thiết kế thanh lịch", 550000, 20, "Metal", "Gọng Kính Cận");
        themDuLieuMau(db, "Gọng Kính Cận Vuông", "Thiết kế vuông hiện đại, phù hợp mọi khuôn mặt", 400000, 28, "Acetate", "Gọng Kính Cận");
        themDuLieuMau(db, "Gọng Kính Cận Oval", "Kiểu dáng oval cổ điển, thanh lịch", 380000, 22, "Plastic", "Gọng Kính Cận");
    }

    private void themDuLieuMauTrongKinh(SQLiteDatabase db) {
        themDuLieuMau(db, "Tròng Kính Chống Ánh Sáng Xanh", "Bảo vệ mắt khỏi ánh sáng xanh từ màn hình", 250000, 50, "Essilor", "Tròng Kính");
        themDuLieuMau(db, "Tròng Kính Đa Tròng", "Tròng đa tròng cho người trung niên", 800000, 15, "Zeiss", "Tròng Kính");
        themDuLieuMau(db, "Tròng Kính Cận Thị", "Tròng kính cận thị độ cao", 300000, 40, "Hoya", "Tròng Kính");
        themDuLieuMau(db, "Tròng Kính Viễn Thị", "Tròng kính viễn thị chất lượng cao", 320000, 35, "Essilor", "Tròng Kính");
    }

    private void themDuLieuMauKinhRam(SQLiteDatabase db) {
        themDuLieuMau(db, "Kính Râm Polarized", "Kính râm phân cực chống chói hiệu quả", 650000, 18, "Ray-Ban", "Kính Râm");
        themDuLieuMau(db, "Kính Râm Aviator", "Thiết kế phi công cổ điển", 750000, 15, "Ray-Ban", "Kính Râm");
        themDuLieuMau(db, "Kính Râm Wayfarer", "Phong cách retro thời thượng", 700000, 20, "Ray-Ban", "Kính Râm");
        themDuLieuMau(db, "Kính Râm Thể Thao", "Kính râm cho hoạt động thể thao", 580000, 25, "Oakley", "Kính Râm");
        themDuLieuMau(db, "Kính Râm Mắt Mèo", "Thiết kế mắt mèo nữ tính", 620000, 22, "Gucci", "Kính Râm");
        themDuLieuMau(db, "Kính Râm Vuông Oversize", "Kính râm vuông to bản thời trang", 680000, 16, "Prada", "Kính Râm");
    }

    private void themDuLieuMauTrongDoiMau(SQLiteDatabase db) {
        themDuLieuMau(db, "Tròng Đổi Màu Transitions", "Tròng tự động đổi màu theo ánh sáng", 900000, 12, "Transitions", "Tròng Đổi Màu");
        themDuLieuMau(db, "Tròng Đổi Màu Photochromic", "Công nghệ photochromic tiên tiến", 850000, 14, "Essilor", "Tròng Đổi Màu");
        themDuLieuMau(db, "Tròng Đổi Màu Nhanh", "Đổi màu nhanh chóng trong 30 giây", 950000, 10, "Zeiss", "Tròng Đổi Màu");
    }

    private void themDuLieuMauKhuyenMai(SQLiteDatabase db) {
        themDuLieuMau(db, "Combo Gọng + Tròng Giá Sốc", "Combo gọng kính + tròng chống ánh sáng xanh", 500000, 30, "Combo", "Khuyến Mãi");
        themDuLieuMau(db, "Kính Râm Giảm 50%", "Kính râm thời trang giảm giá mạnh", 350000, 20, "Sale", "Khuyến Mãi");
        themDuLieuMau(db, "Mua 1 Tặng 1 Gọng Kính", "Mua 1 gọng tặng 1 gọng cùng giá trị", 400000, 25, "Promo", "Khuyến Mãi");
    }
    
    private void themDuLieuMau(SQLiteDatabase db, String ten, String moTa, double gia, int soLuong, String thuongHieu, String loai) {
        String sql = "INSERT INTO " + BANG_SAN_PHAM + 
                " (" + COT_TEN_SAN_PHAM + ", " + COT_MO_TA + ", " + COT_GIA + ", " +
                COT_SO_LUONG_TON + ", " + COT_THUONG_HIEU + ", " + COT_LOAI_KINH + ", " + COT_HINH_ANH + ") VALUES " +
                "('" + ten + "', '" + moTa + "', " + gia + ", " + soLuong + ", '" + thuongHieu + "', '" + loai + "', '')";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + BANG_GIO_HANG);
        db.execSQL("DROP TABLE IF EXISTS " + BANG_CHI_TIET_DON_HANG);
        db.execSQL("DROP TABLE IF EXISTS " + BANG_DON_HANG);
        db.execSQL("DROP TABLE IF EXISTS " + BANG_SAN_PHAM);
        db.execSQL("DROP TABLE IF EXISTS " + BANG_NGUOI_DUNG);
        onCreate(db);
    }
}

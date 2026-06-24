package com.cuahangkinhmat.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.cuahangkinhmat.database.DatabaseHelper;
import com.cuahangkinhmat.model.NguoiDung;

import java.util.ArrayList;
import java.util.List;

public class NguoiDungDAO {
    private DatabaseHelper dbHelper;

    public NguoiDungDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Đăng ký người dùng mới
    public long dangKy(NguoiDung nguoiDung) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(DatabaseHelper.COT_TEN_DANG_NHAP, nguoiDung.getTenDangNhap());
        values.put(DatabaseHelper.COT_MAT_KHAU, nguoiDung.getMatKhau());
        values.put(DatabaseHelper.COT_HO_TEN, nguoiDung.getHoTen());
        values.put(DatabaseHelper.COT_EMAIL, nguoiDung.getEmail());
        values.put(DatabaseHelper.COT_SO_DIEN_THOAI, nguoiDung.getSoDienThoai());
        values.put(DatabaseHelper.COT_DIA_CHI, nguoiDung.getDiaChi());
        values.put(DatabaseHelper.COT_LOAI_TAI_KHOAN, "nguoidung");
        
        long ketQua = db.insert(DatabaseHelper.BANG_NGUOI_DUNG, null, values);
        db.close();
        return ketQua;
    }

    // Đăng nhập
    public NguoiDung dangNhap(String tenDangNhap, String matKhau) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        NguoiDung nguoiDung = null;
        
        String[] cot = {
            DatabaseHelper.COT_MA_NGUOI_DUNG,
            DatabaseHelper.COT_TEN_DANG_NHAP,
            DatabaseHelper.COT_MAT_KHAU,
            DatabaseHelper.COT_HO_TEN,
            DatabaseHelper.COT_EMAIL,
            DatabaseHelper.COT_SO_DIEN_THOAI,
            DatabaseHelper.COT_DIA_CHI,
            DatabaseHelper.COT_LOAI_TAI_KHOAN
        };
        
        String dieuKien = DatabaseHelper.COT_TEN_DANG_NHAP + "=? AND " + 
                         DatabaseHelper.COT_MAT_KHAU + "=?";
        String[] giaTriDieuKien = {tenDangNhap, matKhau};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_NGUOI_DUNG, cot, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            nguoiDung = new NguoiDung();
            nguoiDung.setMaNguoiDung(cursor.getInt(0));
            nguoiDung.setTenDangNhap(cursor.getString(1));
            nguoiDung.setMatKhau(cursor.getString(2));
            nguoiDung.setHoTen(cursor.getString(3));
            nguoiDung.setEmail(cursor.getString(4));
            nguoiDung.setSoDienThoai(cursor.getString(5));
            nguoiDung.setDiaChi(cursor.getString(6));
            nguoiDung.setLoaiTaiKhoan(cursor.getString(7));
            cursor.close();
        }
        
        db.close();
        return nguoiDung;
    }

    // Kiểm tra tên đăng nhập đã tồn tại
    public boolean kiemTraTenDangNhap(String tenDangNhap) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String truyVan = "SELECT * FROM " + DatabaseHelper.BANG_NGUOI_DUNG + 
                        " WHERE " + DatabaseHelper.COT_TEN_DANG_NHAP + "=?";
        Cursor cursor = db.rawQuery(truyVan, new String[]{tenDangNhap});
        boolean tonTai = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return tonTai;
    }

    // Lấy thông tin người dùng theo mã
    public NguoiDung layNguoiDungTheoMa(int maNguoiDung) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        NguoiDung nguoiDung = null;
        
        String[] cot = {
            DatabaseHelper.COT_MA_NGUOI_DUNG,
            DatabaseHelper.COT_TEN_DANG_NHAP,
            DatabaseHelper.COT_MAT_KHAU,
            DatabaseHelper.COT_HO_TEN,
            DatabaseHelper.COT_EMAIL,
            DatabaseHelper.COT_SO_DIEN_THOAI,
            DatabaseHelper.COT_DIA_CHI,
            DatabaseHelper.COT_LOAI_TAI_KHOAN
        };
        
        String dieuKien = DatabaseHelper.COT_MA_NGUOI_DUNG + "=?";
        String[] giaTriDieuKien = {String.valueOf(maNguoiDung)};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_NGUOI_DUNG, cot, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            nguoiDung = new NguoiDung();
            nguoiDung.setMaNguoiDung(cursor.getInt(0));
            nguoiDung.setTenDangNhap(cursor.getString(1));
            nguoiDung.setMatKhau(cursor.getString(2));
            nguoiDung.setHoTen(cursor.getString(3));
            nguoiDung.setEmail(cursor.getString(4));
            nguoiDung.setSoDienThoai(cursor.getString(5));
            nguoiDung.setDiaChi(cursor.getString(6));
            nguoiDung.setLoaiTaiKhoan(cursor.getString(7));
            cursor.close();
        }
        
        db.close();
        return nguoiDung;
    }

    // Cập nhật thông tin người dùng
    public int capNhatNguoiDung(NguoiDung nguoiDung) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(DatabaseHelper.COT_HO_TEN, nguoiDung.getHoTen());
        values.put(DatabaseHelper.COT_EMAIL, nguoiDung.getEmail());
        values.put(DatabaseHelper.COT_SO_DIEN_THOAI, nguoiDung.getSoDienThoai());
        values.put(DatabaseHelper.COT_DIA_CHI, nguoiDung.getDiaChi());
        
        String dieuKien = DatabaseHelper.COT_MA_NGUOI_DUNG + "=?";
        String[] giaTriDieuKien = {String.valueOf(nguoiDung.getMaNguoiDung())};
        
        int ketQua = db.update(DatabaseHelper.BANG_NGUOI_DUNG, values, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Lấy danh sách tất cả người dùng (cho admin)
    public List<NguoiDung> layTatCaNguoiDung() {
        List<NguoiDung> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String truyVan = "SELECT * FROM " + DatabaseHelper.BANG_NGUOI_DUNG;
        Cursor cursor = db.rawQuery(truyVan, null);
        
        if (cursor.moveToFirst()) {
            do {
                NguoiDung nguoiDung = new NguoiDung();
                nguoiDung.setMaNguoiDung(cursor.getInt(0));
                nguoiDung.setTenDangNhap(cursor.getString(1));
                nguoiDung.setMatKhau(cursor.getString(2));
                nguoiDung.setHoTen(cursor.getString(3));
                nguoiDung.setEmail(cursor.getString(4));
                nguoiDung.setSoDienThoai(cursor.getString(5));
                nguoiDung.setDiaChi(cursor.getString(6));
                nguoiDung.setLoaiTaiKhoan(cursor.getString(7));
                danhSach.add(nguoiDung);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }
}

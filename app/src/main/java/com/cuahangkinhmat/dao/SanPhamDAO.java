package com.cuahangkinhmat.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.cuahangkinhmat.database.DatabaseHelper;
import com.cuahangkinhmat.model.SanPham;

import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {
    private DatabaseHelper dbHelper;

    public SanPhamDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    private ContentValues taoGiaTriSanPham(SanPham sanPham) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COT_TEN_SAN_PHAM, sanPham.getTenSanPham());
        values.put(DatabaseHelper.COT_MO_TA, sanPham.getMoTa());
        values.put(DatabaseHelper.COT_GIA, sanPham.getGia());
        values.put(DatabaseHelper.COT_SO_LUONG_TON, sanPham.getSoLuongTon());
        values.put(DatabaseHelper.COT_THUONG_HIEU, sanPham.getThuongHieu());
        values.put(DatabaseHelper.COT_LOAI_KINH, sanPham.getLoaiKinh());
        values.put(DatabaseHelper.COT_HINH_ANH, sanPham.getHinhAnh());
        return values;
    }

    private SanPham taoSanPhamTuCursor(Cursor cursor) {
        SanPham sanPham = new SanPham();
        sanPham.setMaSanPham(cursor.getInt(0));
        sanPham.setTenSanPham(cursor.getString(1));
        sanPham.setMoTa(cursor.getString(2));
        sanPham.setGia(cursor.getDouble(3));
        sanPham.setSoLuongTon(cursor.getInt(4));
        sanPham.setThuongHieu(cursor.getString(5));
        sanPham.setLoaiKinh(cursor.getString(6));
        sanPham.setHinhAnh(cursor.getString(7));
        return sanPham;
    }

    // Thêm sản phẩm mới
    public long themSanPham(SanPham sanPham) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = taoGiaTriSanPham(sanPham);

        long ketQua = db.insert(DatabaseHelper.BANG_SAN_PHAM, null, values);
        db.close();
        return ketQua;
    }

    // Cập nhật sản phẩm
    public int capNhatSanPham(SanPham sanPham) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = taoGiaTriSanPham(sanPham);

        String dieuKien = DatabaseHelper.COT_MA_SAN_PHAM + "=?";
        String[] giaTriDieuKien = {String.valueOf(sanPham.getMaSanPham())};

        int ketQua = db.update(DatabaseHelper.BANG_SAN_PHAM, values, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Xóa sản phẩm
    public int xoaSanPham(int maSanPham) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String dieuKien = DatabaseHelper.COT_MA_SAN_PHAM + "=?";
        String[] giaTriDieuKien = {String.valueOf(maSanPham)};
        
        int ketQua = db.delete(DatabaseHelper.BANG_SAN_PHAM, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Lấy tất cả sản phẩm
    public List<SanPham> layTatCaSanPham() {
        List<SanPham> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String truyVan = "SELECT * FROM " + DatabaseHelper.BANG_SAN_PHAM;
        Cursor cursor = db.rawQuery(truyVan, null);
        
        if (cursor.moveToFirst()) {
            do {
                danhSach.add(taoSanPhamTuCursor(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }

    // Lấy sản phẩm theo mã
    public SanPham laySanPhamTheoMa(int maSanPham) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        SanPham sanPham = null;
        
        String dieuKien = DatabaseHelper.COT_MA_SAN_PHAM + "=?";
        String[] giaTriDieuKien = {String.valueOf(maSanPham)};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_SAN_PHAM, null, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                sanPham = taoSanPhamTuCursor(cursor);
            }
            cursor.close();
        }

        db.close();
        return sanPham;
    }

    // Tìm kiếm sản phẩm theo tên
    public List<SanPham> timKiemSanPham(String tuKhoa) {
        List<SanPham> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String truyVan = "SELECT * FROM " + DatabaseHelper.BANG_SAN_PHAM + 
                        " WHERE " + DatabaseHelper.COT_TEN_SAN_PHAM + " LIKE ?";
        String[] giaTriDieuKien = {"%" + tuKhoa + "%"};
        
        Cursor cursor = db.rawQuery(truyVan, giaTriDieuKien);
        
        if (cursor.moveToFirst()) {
            do {
                danhSach.add(taoSanPhamTuCursor(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }

    // Lấy sản phẩm theo loại
    public List<SanPham> laySanPhamTheoLoai(String loaiKinh) {
        List<SanPham> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String dieuKien = DatabaseHelper.COT_LOAI_KINH + "=?";
        String[] giaTriDieuKien = {loaiKinh};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_SAN_PHAM, null, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor.moveToFirst()) {
            do {
                danhSach.add(taoSanPhamTuCursor(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }
}

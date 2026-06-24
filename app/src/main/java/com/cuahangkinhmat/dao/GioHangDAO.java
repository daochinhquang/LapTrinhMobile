package com.cuahangkinhmat.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.cuahangkinhmat.database.DatabaseHelper;
import com.cuahangkinhmat.model.GioHang;
import com.cuahangkinhmat.model.SanPham;

import java.util.ArrayList;
import java.util.List;

public class GioHangDAO {
    private DatabaseHelper dbHelper;
    private SanPhamDAO sanPhamDAO;

    public GioHangDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
        sanPhamDAO = new SanPhamDAO(context);
    }

    // Thêm sản phẩm vào giỏ hàng
    public long themVaoGioHang(int maNguoiDung, int maSanPham, int soLuong) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        
        // Kiểm tra sản phẩm đã có trong giỏ hàng chưa
        String truyVan = "SELECT * FROM " + DatabaseHelper.BANG_GIO_HANG + 
                        " WHERE " + DatabaseHelper.COT_MA_NGUOI_DUNG_GH + "=? AND " +
                        DatabaseHelper.COT_MA_SAN_PHAM_GH + "=?";
        Cursor cursor = db.rawQuery(truyVan, new String[]{String.valueOf(maNguoiDung), String.valueOf(maSanPham)});
        
        long ketQua;
        if (cursor.getCount() > 0) {
            // Nếu đã có thì cập nhật số lượng
            cursor.moveToFirst();
            int soLuongCu = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COT_SO_LUONG_GH));
            int soLuongMoi = soLuongCu + soLuong;
            
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COT_SO_LUONG_GH, soLuongMoi);
            
            String dieuKien = DatabaseHelper.COT_MA_NGUOI_DUNG_GH + "=? AND " +
                            DatabaseHelper.COT_MA_SAN_PHAM_GH + "=?";
            String[] giaTriDieuKien = {String.valueOf(maNguoiDung), String.valueOf(maSanPham)};
            
            ketQua = db.update(DatabaseHelper.BANG_GIO_HANG, values, dieuKien, giaTriDieuKien);
        } else {
            // Nếu chưa có thì thêm mới
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COT_MA_NGUOI_DUNG_GH, maNguoiDung);
            values.put(DatabaseHelper.COT_MA_SAN_PHAM_GH, maSanPham);
            values.put(DatabaseHelper.COT_SO_LUONG_GH, soLuong);
            
            ketQua = db.insert(DatabaseHelper.BANG_GIO_HANG, null, values);
        }
        
        cursor.close();
        db.close();
        return ketQua;
    }

    // Lấy danh sách giỏ hàng của người dùng
    public List<GioHang> layGioHangTheoNguoiDung(int maNguoiDung) {
        List<GioHang> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String dieuKien = DatabaseHelper.COT_MA_NGUOI_DUNG_GH + "=?";
        String[] giaTriDieuKien = {String.valueOf(maNguoiDung)};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_GIO_HANG, null, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor.moveToFirst()) {
            do {
                GioHang gioHang = new GioHang();
                gioHang.setMaGioHang(cursor.getInt(0));
                gioHang.setMaNguoiDung(cursor.getInt(1));
                gioHang.setMaSanPham(cursor.getInt(2));
                gioHang.setSoLuong(cursor.getInt(3));
                
                // Lấy thông tin sản phẩm
                SanPham sanPham = sanPhamDAO.laySanPhamTheoMa(gioHang.getMaSanPham());
                gioHang.setSanPham(sanPham);
                
                danhSach.add(gioHang);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }

    // Cập nhật số lượng sản phẩm trong giỏ hàng
    public int capNhatSoLuong(int maGioHang, int soLuong) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COT_SO_LUONG_GH, soLuong);
        
        String dieuKien = DatabaseHelper.COT_MA_GIO_HANG + "=?";
        String[] giaTriDieuKien = {String.valueOf(maGioHang)};
        
        int ketQua = db.update(DatabaseHelper.BANG_GIO_HANG, values, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Xóa sản phẩm khỏi giỏ hàng
    public int xoaKhoiGioHang(int maGioHang) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String dieuKien = DatabaseHelper.COT_MA_GIO_HANG + "=?";
        String[] giaTriDieuKien = {String.valueOf(maGioHang)};
        
        int ketQua = db.delete(DatabaseHelper.BANG_GIO_HANG, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Xóa toàn bộ giỏ hàng của người dùng
    public int xoaToanBoGioHang(int maNguoiDung) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String dieuKien = DatabaseHelper.COT_MA_NGUOI_DUNG_GH + "=?";
        String[] giaTriDieuKien = {String.valueOf(maNguoiDung)};
        
        int ketQua = db.delete(DatabaseHelper.BANG_GIO_HANG, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Tính tổng tiền giỏ hàng
    public double tinhTongTien(int maNguoiDung) {
        List<GioHang> danhSach = layGioHangTheoNguoiDung(maNguoiDung);
        double tongTien = 0;
        
        for (GioHang gioHang : danhSach) {
            tongTien += gioHang.tinhThanhTien();
        }
        
        return tongTien;
    }
}

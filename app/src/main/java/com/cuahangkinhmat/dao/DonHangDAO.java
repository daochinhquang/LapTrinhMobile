package com.cuahangkinhmat.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.cuahangkinhmat.database.DatabaseHelper;
import com.cuahangkinhmat.model.ChiTietDonHang;
import com.cuahangkinhmat.model.DonHang;
import com.cuahangkinhmat.model.GioHang;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DonHangDAO {
    private static final String TRANG_THAI_CHO_XAC_NHAN = "cho xac nhan";

    private DatabaseHelper dbHelper;
    private SanPhamDAO sanPhamDAO;

    public DonHangDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
        sanPhamDAO = new SanPhamDAO(context);
    }

    private double tinhTongTien(List<GioHang> danhSachGioHang) {
        double tongTien = 0;
        for (GioHang gioHang : danhSachGioHang) {
            tongTien += gioHang.tinhThanhTien();
        }
        return tongTien;
    }

    private String layNgayHienTai() {
        SimpleDateFormat dinhDangNgay = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", new Locale("vi", "VN"));
        return dinhDangNgay.format(new Date());
    }

    private ContentValues taoGiaTriDonHang(int maNguoiDung, double tongTien, String diaChiGiao) {
        ContentValues valuesDonHang = new ContentValues();
        valuesDonHang.put(DatabaseHelper.COT_MA_NGUOI_DUNG_DH, maNguoiDung);
        valuesDonHang.put(DatabaseHelper.COT_NGAY_DAT, layNgayHienTai());
        valuesDonHang.put(DatabaseHelper.COT_TONG_TIEN, tongTien);
        valuesDonHang.put(DatabaseHelper.COT_TRANG_THAI, TRANG_THAI_CHO_XAC_NHAN);
        valuesDonHang.put(DatabaseHelper.COT_DIA_CHI_GIAO, diaChiGiao);
        return valuesDonHang;
    }

    private ContentValues taoGiaTriChiTietDonHang(long maDonHang, GioHang gioHang) {
        ContentValues valuesChiTiet = new ContentValues();
        valuesChiTiet.put(DatabaseHelper.COT_MA_DON_HANG_CT, maDonHang);
        valuesChiTiet.put(DatabaseHelper.COT_MA_SAN_PHAM_CT, gioHang.getMaSanPham());
        valuesChiTiet.put(DatabaseHelper.COT_SO_LUONG, gioHang.getSoLuong());
        valuesChiTiet.put(DatabaseHelper.COT_DON_GIA, gioHang.getSanPham().getGia());
        return valuesChiTiet;
    }

    private DonHang taoDonHangTuCursor(Cursor cursor) {
        DonHang donHang = new DonHang();
        donHang.setMaDonHang(cursor.getInt(0));
        donHang.setMaNguoiDung(cursor.getInt(1));
        donHang.setNgayDat(cursor.getString(2));
        donHang.setTongTien(cursor.getDouble(3));
        donHang.setTrangThai(cursor.getString(4));
        donHang.setDiaChiGiao(cursor.getString(5));
        return donHang;
    }

    // Tạo đơn hàng từ giỏ hàng
    public long taoDonHang(int maNguoiDung, List<GioHang> danhSachGioHang, String diaChiGiao) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        double tongTien = tinhTongTien(danhSachGioHang);
        ContentValues valuesDonHang = taoGiaTriDonHang(maNguoiDung, tongTien, diaChiGiao);

        long maDonHang = db.insert(DatabaseHelper.BANG_DON_HANG, null, valuesDonHang);

        if (maDonHang > 0) {
            for (GioHang gioHang : danhSachGioHang) {
                ContentValues valuesChiTiet = taoGiaTriChiTietDonHang(maDonHang, gioHang);
                db.insert(DatabaseHelper.BANG_CHI_TIET_DON_HANG, null, valuesChiTiet);
            }
        }

        db.close();
        return maDonHang;
    }

    // Lấy danh sách đơn hàng của người dùng
    public List<DonHang> layDonHangTheoNguoiDung(int maNguoiDung) {
        List<DonHang> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String dieuKien = DatabaseHelper.COT_MA_NGUOI_DUNG_DH + "=?";
        String[] giaTriDieuKien = {String.valueOf(maNguoiDung)};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_DON_HANG, null, dieuKien, 
                                giaTriDieuKien, null, null, 
                                DatabaseHelper.COT_MA_DON_HANG + " DESC");
        
        if (cursor.moveToFirst()) {
            do {
                danhSach.add(taoDonHangTuCursor(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }

    // Lấy tất cả đơn hàng (cho admin)
    public List<DonHang> layTatCaDonHang() {
        List<DonHang> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String truyVan = "SELECT * FROM " + DatabaseHelper.BANG_DON_HANG + 
                        " ORDER BY " + DatabaseHelper.COT_MA_DON_HANG + " DESC";
        Cursor cursor = db.rawQuery(truyVan, null);
        
        if (cursor.moveToFirst()) {
            do {
                danhSach.add(taoDonHangTuCursor(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }

    // Lấy chi tiết đơn hàng
    public List<ChiTietDonHang> layChiTietDonHang(int maDonHang) {
        List<ChiTietDonHang> danhSach = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String dieuKien = DatabaseHelper.COT_MA_DON_HANG_CT + "=?";
        String[] giaTriDieuKien = {String.valueOf(maDonHang)};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_CHI_TIET_DON_HANG, null, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor.moveToFirst()) {
            do {
                ChiTietDonHang chiTiet = new ChiTietDonHang();
                chiTiet.setMaChiTiet(cursor.getInt(0));
                chiTiet.setMaDonHang(cursor.getInt(1));
                chiTiet.setMaSanPham(cursor.getInt(2));
                chiTiet.setSoLuong(cursor.getInt(3));
                chiTiet.setDonGia(cursor.getDouble(4));
                
                // Lấy thông tin sản phẩm
                chiTiet.setSanPham(sanPhamDAO.laySanPhamTheoMa(chiTiet.getMaSanPham()));
                
                danhSach.add(chiTiet);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return danhSach;
    }

    // Cập nhật trạng thái đơn hàng
    public int capNhatTrangThai(int maDonHang, String trangThai) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COT_TRANG_THAI, trangThai);
        
        String dieuKien = DatabaseHelper.COT_MA_DON_HANG + "=?";
        String[] giaTriDieuKien = {String.valueOf(maDonHang)};
        
        int ketQua = db.update(DatabaseHelper.BANG_DON_HANG, values, dieuKien, giaTriDieuKien);
        db.close();
        return ketQua;
    }

    // Lấy đơn hàng theo mã
    public DonHang layDonHangTheoMa(int maDonHang) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        DonHang donHang = null;
        
        String dieuKien = DatabaseHelper.COT_MA_DON_HANG + "=?";
        String[] giaTriDieuKien = {String.valueOf(maDonHang)};
        
        Cursor cursor = db.query(DatabaseHelper.BANG_DON_HANG, null, dieuKien, 
                                giaTriDieuKien, null, null, null);
        
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                donHang = taoDonHangTuCursor(cursor);
            }
            cursor.close();
        }

        db.close();
        return donHang;
    }
}

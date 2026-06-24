package com.cuahangkinhmat.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.cuahangkinhmat.dao.DonHangDAO;
import com.cuahangkinhmat.dao.NguoiDungDAO;
import com.cuahangkinhmat.dao.SanPhamDAO;
import com.cuahangkinhmat.model.DonHang;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class ThongKeActivity extends BaseActivity {
    
    private TextView tvTongDoanhThu, tvTongDonHang, tvTongSanPham, tvTongNguoiDung;
    private TextView tvDonChoXacNhan, tvDonDangGiao, tvDonHoanThanh, tvDonHuy;
    private Button btnQuayLai;
    
    private DonHangDAO donHangDAO;
    private SanPhamDAO sanPhamDAO;
    private NguoiDungDAO nguoiDungDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_ke);
        
        khoiTao();
        hienThiThongKe();
        
        btnQuayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    
    private void khoiTao() {
        tvTongDoanhThu = findViewById(R.id.tvTongDoanhThu);
        tvTongDonHang = findViewById(R.id.tvTongDonHang);
        tvTongSanPham = findViewById(R.id.tvTongSanPham);
        tvTongNguoiDung = findViewById(R.id.tvTongNguoiDung);
        tvDonChoXacNhan = findViewById(R.id.tvDonChoXacNhan);
        tvDonDangGiao = findViewById(R.id.tvDonDangGiao);
        tvDonHoanThanh = findViewById(R.id.tvDonHoanThanh);
        tvDonHuy = findViewById(R.id.tvDonHuy);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        donHangDAO = new DonHangDAO(this);
        sanPhamDAO = new SanPhamDAO(this);
        nguoiDungDAO = new NguoiDungDAO(this);
    }
    
    private void hienThiThongKe() {
        List<DonHang> danhSachDonHang = donHangDAO.layTatCaDonHang();
        
        // Tính tổng doanh thu
        double tongDoanhThu = 0;
        int donChoXacNhan = 0;
        int donDangGiao = 0;
        int donHoanThanh = 0;
        int donHuy = 0;
        
        for (DonHang donHang : danhSachDonHang) {
            if (donHang.getTrangThai().equals("hoan thanh")) {
                tongDoanhThu += donHang.getTongTien();
                donHoanThanh++;
            } else if (donHang.getTrangThai().equals("cho xac nhan")) {
                donChoXacNhan++;
            } else if (donHang.getTrangThai().equals("dang giao")) {
                donDangGiao++;
            } else if (donHang.getTrangThai().equals("huy")) {
                donHuy++;
            }
        }
        
        NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        tvTongDoanhThu.setText(dinhDangTien.format(tongDoanhThu));
        tvTongDonHang.setText(String.valueOf(danhSachDonHang.size()));
        tvTongSanPham.setText(String.valueOf(sanPhamDAO.layTatCaSanPham().size()));
        tvTongNguoiDung.setText(String.valueOf(nguoiDungDAO.layTatCaNguoiDung().size()));
        
        tvDonChoXacNhan.setText(String.valueOf(donChoXacNhan));
        tvDonDangGiao.setText(String.valueOf(donDangGiao));
        tvDonHoanThanh.setText(String.valueOf(donHoanThanh));
        tvDonHuy.setText(String.valueOf(donHuy));
    }
}

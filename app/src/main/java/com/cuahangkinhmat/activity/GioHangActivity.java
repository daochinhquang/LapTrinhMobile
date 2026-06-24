package com.cuahangkinhmat.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.GioHangAdapter;
import com.cuahangkinhmat.dao.DonHangDAO;
import com.cuahangkinhmat.dao.GioHangDAO;
import com.cuahangkinhmat.model.GioHang;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class GioHangActivity extends BaseActivity {
    
    private RecyclerView rvGioHang;
    private TextView tvTongTien, tvThongBao;
    private Button btnDatHang, btnQuayLai;
    
    private GioHangDAO gioHangDAO;
    private DonHangDAO donHangDAO;
    private GioHangAdapter gioHangAdapter;
    private List<GioHang> danhSachGioHang;
    private int maNguoiDung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gio_hang);
        
        khoiTao();
        taiDanhSachGioHang();
        
        btnDatHang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datHang();
            }
        });
        
        btnQuayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    
    private void khoiTao() {
        rvGioHang = findViewById(R.id.rvGioHang);
        tvTongTien = findViewById(R.id.tvTongTien);
        tvThongBao = findViewById(R.id.tvThongBao);
        btnDatHang = findViewById(R.id.btnDatHang);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        gioHangDAO = new GioHangDAO(this);
        donHangDAO = new DonHangDAO(this);
        
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        maNguoiDung = sharedPref.getInt("maNguoiDung", 0);
        
        rvGioHang.setLayoutManager(new LinearLayoutManager(this));
    }
    
    private void taiDanhSachGioHang() {
        danhSachGioHang = gioHangDAO.layGioHangTheoNguoiDung(maNguoiDung);
        
        if (danhSachGioHang.isEmpty()) {
            tvThongBao.setVisibility(View.VISIBLE);
            rvGioHang.setVisibility(View.GONE);
            btnDatHang.setEnabled(false);
            tvTongTien.setText("0đ");
        } else {
            tvThongBao.setVisibility(View.GONE);
            rvGioHang.setVisibility(View.VISIBLE);
            btnDatHang.setEnabled(true);
            
            gioHangAdapter = new GioHangAdapter(this, danhSachGioHang, new GioHangAdapter.GioHangListener() {
                @Override
                public void onCapNhatSoLuong() {
                    capNhatTongTien();
                }
                
                @Override
                public void onXoa() {
                    taiDanhSachGioHang();
                }
            });
            rvGioHang.setAdapter(gioHangAdapter);
            
            capNhatTongTien();
        }
    }
    
    private void capNhatTongTien() {
        double tongTien = gioHangDAO.tinhTongTien(maNguoiDung);
        NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        tvTongTien.setText(dinhDangTien.format(tongTien));
    }
    
    private void datHang() {
        if (danhSachGioHang.isEmpty()) {
            Toast.makeText(this, "Giỏ hàng trống", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Lấy địa chỉ từ thông tin người dùng
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        String diaChiGiao = "Địa chỉ mặc định"; // Có thể cho người dùng nhập địa chỉ mới
        
        long maDonHang = donHangDAO.taoDonHang(maNguoiDung, danhSachGioHang, diaChiGiao);
        
        if (maDonHang > 0) {
            // Xóa giỏ hàng sau khi đặt hàng thành công
            gioHangDAO.xoaToanBoGioHang(maNguoiDung);
            
            Toast.makeText(this, "Đặt hàng thành công! Mã đơn hàng: " + maDonHang, Toast.LENGTH_LONG).show();
            
            Intent intent = new Intent(GioHangActivity.this, DonHangCuaToiActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Đặt hàng thất bại", Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        taiDanhSachGioHang();
    }
}

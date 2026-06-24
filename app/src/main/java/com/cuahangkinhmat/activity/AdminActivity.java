package com.cuahangkinhmat.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.cuahangkinhmat.R;

public class AdminActivity extends BaseActivity {
    
    private TextView tvChaoMung;
    private Button btnQuanLySanPham, btnQuanLyDonHang, btnQuanLyNguoiDung, btnThongKe, btnDangXuat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);
        
        khoiTao();
        hienThiThongTin();
        
        btnQuanLySanPham.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, QuanLySanPhamActivity.class);
                startActivity(intent);
            }
        });
        
        btnQuanLyDonHang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, QuanLyDonHangActivity.class);
                startActivity(intent);
            }
        });
        
        btnQuanLyNguoiDung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, QuanLyNguoiDungActivity.class);
                startActivity(intent);
            }
        });
        
        btnThongKe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, ThongKeActivity.class);
                startActivity(intent);
            }
        });
        
        btnDangXuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xuLyDangXuat();
            }
        });
    }
    
    private void khoiTao() {
        tvChaoMung = findViewById(R.id.tvChaoMung);
        btnQuanLySanPham = findViewById(R.id.btnQuanLySanPham);
        btnQuanLyDonHang = findViewById(R.id.btnQuanLyDonHang);
        btnQuanLyNguoiDung = findViewById(R.id.btnQuanLyNguoiDung);
        btnThongKe = findViewById(R.id.btnThongKe);
        btnDangXuat = findViewById(R.id.btnDangXuat);
    }
    
    private void hienThiThongTin() {
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        String hoTen = sharedPref.getString("hoTen", "Admin");
        tvChaoMung.setText("Chào mừng, " + hoTen);
    }
    
    private void xuLyDangXuat() {
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.clear();
        editor.apply();
        
        Intent intent = new Intent(AdminActivity.this, DangNhapActivity.class);
        startActivity(intent);
        finish();
    }
}

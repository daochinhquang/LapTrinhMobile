package com.cuahangkinhmat.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.cuahangkinhmat.dao.NguoiDungDAO;
import com.cuahangkinhmat.model.NguoiDung;

import com.cuahangkinhmat.R;

public class DangNhapActivity extends BaseActivity {
    
    private EditText edtTenDangNhap, edtMatKhau;
    private Button btnDangNhap;
    private TextView tvDangKy;
    private NguoiDungDAO nguoiDungDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_nhap);
        
        khoiTao();
        
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xuLyDangNhap();
            }
        });
        
        tvDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DangNhapActivity.this, DangKyActivity.class);
                startActivity(intent);
            }
        });
    }
    
    private void khoiTao() {
        edtTenDangNhap = findViewById(R.id.edtTenDangNhap);
        edtMatKhau = findViewById(R.id.edtMatKhau);
        btnDangNhap = findViewById(R.id.btnDangNhap);
        tvDangKy = findViewById(R.id.tvDangKy);
        
        nguoiDungDAO = new NguoiDungDAO(this);
    }
    
    private void xuLyDangNhap() {
        String tenDangNhap = edtTenDangNhap.getText().toString().trim();
        String matKhau = edtMatKhau.getText().toString().trim();
        
        if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }
        
        NguoiDung nguoiDung = nguoiDungDAO.dangNhap(tenDangNhap, matKhau);
        
        if (nguoiDung != null) {
            // Lưu thông tin đăng nhập
            SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putInt("maNguoiDung", nguoiDung.getMaNguoiDung());
            editor.putString("tenDangNhap", nguoiDung.getTenDangNhap());
            editor.putString("hoTen", nguoiDung.getHoTen());
            editor.putString("email", nguoiDung.getEmail() != null ? nguoiDung.getEmail() : "");
            editor.putString("loaiTaiKhoan", nguoiDung.getLoaiTaiKhoan());
            editor.apply();
            
            Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
            
            // Chuyển đến màn hình tương ứng
            Intent intent;
            if (nguoiDung.laAdmin()) {
                intent = new Intent(DangNhapActivity.this, AdminActivity.class);
            } else {
                intent = new Intent(DangNhapActivity.this, TrangChuActivity.class);
            }
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Tên đăng nhập hoặc mật khẩu không đúng", Toast.LENGTH_SHORT).show();
        }
    }
}

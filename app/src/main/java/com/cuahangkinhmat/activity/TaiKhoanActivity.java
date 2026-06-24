package com.cuahangkinhmat.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.cuahangkinhmat.dao.NguoiDungDAO;
import com.cuahangkinhmat.model.NguoiDung;

import com.cuahangkinhmat.R;

public class TaiKhoanActivity extends BaseActivity {
    
    private EditText edtHoTen, edtEmail, edtSoDienThoai, edtDiaChi;
    private Button btnCapNhat, btnQuayLai;
    
    private NguoiDungDAO nguoiDungDAO;
    private int maNguoiDung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tai_khoan);
        
        khoiTao();
        hienThiThongTin();
        
        btnCapNhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                capNhatThongTin();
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
        edtHoTen = findViewById(R.id.edtHoTen);
        edtEmail = findViewById(R.id.edtEmail);
        edtSoDienThoai = findViewById(R.id.edtSoDienThoai);
        edtDiaChi = findViewById(R.id.edtDiaChi);
        btnCapNhat = findViewById(R.id.btnCapNhat);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        nguoiDungDAO = new NguoiDungDAO(this);
        
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        maNguoiDung = sharedPref.getInt("maNguoiDung", 0);
    }
    
    private void hienThiThongTin() {
        NguoiDung nguoiDung = nguoiDungDAO.layNguoiDungTheoMa(maNguoiDung);
        
        if (nguoiDung != null) {
            edtHoTen.setText(nguoiDung.getHoTen());
            edtEmail.setText(nguoiDung.getEmail());
            edtSoDienThoai.setText(nguoiDung.getSoDienThoai());
            edtDiaChi.setText(nguoiDung.getDiaChi());
        }
    }
    
    private void capNhatThongTin() {
        String hoTen = edtHoTen.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String soDienThoai = edtSoDienThoai.getText().toString().trim();
        String diaChi = edtDiaChi.getText().toString().trim();
        
        if (hoTen.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập họ tên", Toast.LENGTH_SHORT).show();
            return;
        }
        
        NguoiDung nguoiDung = nguoiDungDAO.layNguoiDungTheoMa(maNguoiDung);
        nguoiDung.setHoTen(hoTen);
        nguoiDung.setEmail(email);
        nguoiDung.setSoDienThoai(soDienThoai);
        nguoiDung.setDiaChi(diaChi);
        
        int ketQua = nguoiDungDAO.capNhatNguoiDung(nguoiDung);
        
        if (ketQua > 0) {
            Toast.makeText(this, "Cập nhật thông tin thành công", Toast.LENGTH_SHORT).show();
            
            // Cập nhật SharedPreferences
            SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putString("hoTen", hoTen);
            editor.apply();
        } else {
            Toast.makeText(this, "Cập nhật thông tin thất bại", Toast.LENGTH_SHORT).show();
        }
    }
}

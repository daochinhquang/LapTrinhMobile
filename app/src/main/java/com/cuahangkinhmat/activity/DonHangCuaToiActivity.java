package com.cuahangkinhmat.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.DonHangAdapter;
import com.cuahangkinhmat.dao.DonHangDAO;
import com.cuahangkinhmat.model.DonHang;

import java.util.List;

import com.cuahangkinhmat.R;

public class DonHangCuaToiActivity extends BaseActivity {
    
    private RecyclerView rvDonHang;
    private TextView tvThongBao;
    private Button btnQuayLai;
    
    private DonHangDAO donHangDAO;
    private DonHangAdapter adapter;
    private List<DonHang> danhSachDonHang;
    private int maNguoiDung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_don_hang_cua_toi);
        
        khoiTao();
        taiDanhSach();
        
        btnQuayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    
    private void khoiTao() {
        rvDonHang = findViewById(R.id.rvDonHang);
        tvThongBao = findViewById(R.id.tvThongBao);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        donHangDAO = new DonHangDAO(this);
        
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        maNguoiDung = sharedPref.getInt("maNguoiDung", 0);
        
        rvDonHang.setLayoutManager(new LinearLayoutManager(this));
    }
    
    private void taiDanhSach() {
        danhSachDonHang = donHangDAO.layDonHangTheoNguoiDung(maNguoiDung);
        
        if (danhSachDonHang.isEmpty()) {
            tvThongBao.setVisibility(View.VISIBLE);
            rvDonHang.setVisibility(View.GONE);
        } else {
            tvThongBao.setVisibility(View.GONE);
            rvDonHang.setVisibility(View.VISIBLE);
            
            adapter = new DonHangAdapter(this, danhSachDonHang, false);
            rvDonHang.setAdapter(adapter);
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        taiDanhSach();
    }
}

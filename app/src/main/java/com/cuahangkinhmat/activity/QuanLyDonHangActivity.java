package com.cuahangkinhmat.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.DonHangAdapter;
import com.cuahangkinhmat.dao.DonHangDAO;
import com.cuahangkinhmat.model.DonHang;

import java.util.List;

import com.cuahangkinhmat.R;

public class QuanLyDonHangActivity extends BaseActivity {
    
    private RecyclerView rvDonHang;
    private Button btnQuayLai;
    
    private DonHangDAO donHangDAO;
    private DonHangAdapter adapter;
    private List<DonHang> danhSachDonHang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_don_hang);
        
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
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        donHangDAO = new DonHangDAO(this);
        rvDonHang.setLayoutManager(new LinearLayoutManager(this));
    }
    
    private void taiDanhSach() {
        danhSachDonHang = donHangDAO.layTatCaDonHang();
        adapter = new DonHangAdapter(this, danhSachDonHang, true);
        rvDonHang.setAdapter(adapter);
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        taiDanhSach();
    }
}

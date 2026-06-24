package com.cuahangkinhmat.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.NguoiDungAdapter;
import com.cuahangkinhmat.dao.NguoiDungDAO;
import com.cuahangkinhmat.model.NguoiDung;

import java.util.List;

import com.cuahangkinhmat.R;

public class QuanLyNguoiDungActivity extends BaseActivity {
    
    private RecyclerView rvNguoiDung;
    private Button btnQuayLai;
    
    private NguoiDungDAO nguoiDungDAO;
    private NguoiDungAdapter adapter;
    private List<NguoiDung> danhSachNguoiDung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_nguoi_dung);
        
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
        rvNguoiDung = findViewById(R.id.rvNguoiDung);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        nguoiDungDAO = new NguoiDungDAO(this);
        rvNguoiDung.setLayoutManager(new LinearLayoutManager(this));
    }
    
    private void taiDanhSach() {
        danhSachNguoiDung = nguoiDungDAO.layTatCaNguoiDung();
        adapter = new NguoiDungAdapter(this, danhSachNguoiDung);
        rvNguoiDung.setAdapter(adapter);
    }
}

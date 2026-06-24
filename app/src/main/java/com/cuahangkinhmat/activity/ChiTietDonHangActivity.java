package com.cuahangkinhmat.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.ChiTietDonHangAdapter;
import com.cuahangkinhmat.dao.DonHangDAO;
import com.cuahangkinhmat.model.ChiTietDonHang;
import com.cuahangkinhmat.model.DonHang;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class ChiTietDonHangActivity extends BaseActivity {
    
    private TextView tvMaDonHang, tvNgayDat, tvTongTien, tvTrangThai, tvDiaChiGiao;
    private RecyclerView rvChiTiet;
    private Spinner spinnerTrangThai;
    private Button btnCapNhatTrangThai, btnQuayLai;
    
    private DonHangDAO donHangDAO;
    private ChiTietDonHangAdapter adapter;
    private int maDonHang;
    private boolean laAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_don_hang);
        
        khoiTao();
        
        maDonHang = getIntent().getIntExtra("maDonHang", 0);
        laAdmin = getIntent().getBooleanExtra("laAdmin", false);
        
        if (maDonHang > 0) {
            hienThiChiTiet();
        }
        
        if (!laAdmin) {
            spinnerTrangThai.setVisibility(View.GONE);
            btnCapNhatTrangThai.setVisibility(View.GONE);
        }
        
        btnCapNhatTrangThai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                capNhatTrangThai();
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
        tvMaDonHang = findViewById(R.id.tvMaDonHang);
        tvNgayDat = findViewById(R.id.tvNgayDat);
        tvTongTien = findViewById(R.id.tvTongTien);
        tvTrangThai = findViewById(R.id.tvTrangThai);
        tvDiaChiGiao = findViewById(R.id.tvDiaChiGiao);
        rvChiTiet = findViewById(R.id.rvChiTiet);
        spinnerTrangThai = findViewById(R.id.spinnerTrangThai);
        btnCapNhatTrangThai = findViewById(R.id.btnCapNhatTrangThai);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        donHangDAO = new DonHangDAO(this);
        rvChiTiet.setLayoutManager(new LinearLayoutManager(this));
        
        // Thiết lập spinner trạng thái
        String[] trangThaiList = {"cho xac nhan", "dang giao", "hoan thanh", "huy"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, trangThaiList);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTrangThai.setAdapter(spinnerAdapter);
    }
    
    private void hienThiChiTiet() {
        DonHang donHang = donHangDAO.layDonHangTheoMa(maDonHang);
        
        if (donHang != null) {
            tvMaDonHang.setText("Đơn hàng #" + donHang.getMaDonHang());
            tvNgayDat.setText("Ngày đặt: " + donHang.getNgayDat());
            tvTrangThai.setText("Trạng thái: " + donHang.getTrangThai().toUpperCase());
            tvDiaChiGiao.setText("Địa chỉ giao: " + donHang.getDiaChiGiao());
            
            NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
            tvTongTien.setText("Tổng tiền: " + dinhDangTien.format(donHang.getTongTien()));
            
            // Thiết lập spinner theo trạng thái hiện tại
            String[] trangThaiList = {"cho xac nhan", "dang giao", "hoan thanh", "huy"};
            for (int i = 0; i < trangThaiList.length; i++) {
                if (trangThaiList[i].equals(donHang.getTrangThai())) {
                    spinnerTrangThai.setSelection(i);
                    break;
                }
            }
        }
        
        // Hiển thị chi tiết sản phẩm
        List<ChiTietDonHang> danhSachChiTiet = donHangDAO.layChiTietDonHang(maDonHang);
        adapter = new ChiTietDonHangAdapter(this, danhSachChiTiet);
        rvChiTiet.setAdapter(adapter);
    }
    
    private void capNhatTrangThai() {
        String trangThaiMoi = spinnerTrangThai.getSelectedItem().toString();
        int ketQua = donHangDAO.capNhatTrangThai(maDonHang, trangThaiMoi);
        
        if (ketQua > 0) {
            Toast.makeText(this, "Cập nhật trạng thái thành công", Toast.LENGTH_SHORT).show();
            hienThiChiTiet();
        } else {
            Toast.makeText(this, "Cập nhật trạng thái thất bại", Toast.LENGTH_SHORT).show();
        }
    }
}

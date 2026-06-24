package com.cuahangkinhmat.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.SanPhamAdapter;
import com.cuahangkinhmat.dao.SanPhamDAO;
import com.cuahangkinhmat.model.SanPham;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

import com.cuahangkinhmat.R;

public class TrangChuActivity extends BaseActivity implements NavigationView.OnNavigationItemSelectedListener {
    private static final String LOAI_TAT_CA = "Tất Cả";
    private static final String LOAI_GONG_KINH_CAN = "Gọng Kính Cận";
    private static final String LOAI_TRONG_KINH = "Tròng Kính";
    private static final String LOAI_KINH_RAM = "Kính Râm";
    private static final String LOAI_TRONG_DOI_MAU = "Tròng Đổi Màu";
    private static final String LOAI_KHUYEN_MAI = "Khuyến Mãi";
    private static final String TEN_FILE_DANG_NHAP = "ThongTinDangNhap";
    private static final String KHOA_HO_TEN = "hoTen";
    private static final String KHOA_EMAIL = "email";
    private static final String TEN_MAC_DINH = "Khách hàng";

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private TextView tvTieuDe;
    private EditText edtTimKiem;
    private RecyclerView rvSanPham;
    private Button btnGioHang, btnTatCa, btnGongKinhCan, btnTrongKinh, btnKinhRam, btnTrongDoiMau;

    private SanPhamDAO sanPhamDAO;
    private SanPhamAdapter sanPhamAdapter;
    private List<SanPham> danhSachSanPham;
    private List<SanPham> danhSachSanPhamGoc;
    private String loaiHienTai = LOAI_TAT_CA;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trang_chu);
        
        try {
            khoiTao();
            thieLapToolbar();
            thieLapNavigationDrawer();
            hienThiThongTinNguoiDung();
            taiDanhSachSanPham(LOAI_TAT_CA);
            
            // Xử lý tìm kiếm
            edtTimKiem.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    timKiemSanPham(s.toString());
                }
                
                @Override
                public void afterTextChanged(Editable s) {}
            });
            
            thietLapNutDanhMuc();
            btnGioHang.setOnClickListener(v -> moManHinh(GioHangActivity.class));
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    private void khoiTao() {
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        toolbar = findViewById(R.id.toolbar);
        tvTieuDe = findViewById(R.id.tvTieuDe);
        edtTimKiem = findViewById(R.id.edtTimKiem);
        rvSanPham = findViewById(R.id.rvSanPham);
        btnGioHang = findViewById(R.id.btnGioHang);
        btnTatCa = findViewById(R.id.btnTatCa);
        btnGongKinhCan = findViewById(R.id.btnGongKinhCan);
        btnTrongKinh = findViewById(R.id.btnTrongKinh);
        btnKinhRam = findViewById(R.id.btnKinhRam);
        btnTrongDoiMau = findViewById(R.id.btnTrongDoiMau);
        
        sanPhamDAO = new SanPhamDAO(this);
        rvSanPham.setLayoutManager(new GridLayoutManager(this, 2));
    }
    
    private void thieLapToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }
    
    private void thieLapNavigationDrawer() {
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.mo_menu, R.string.dong_menu
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        
        navigationView.setNavigationItemSelectedListener(this);
    }
    
    private void hienThiThongTinNguoiDung() {
        View headerView = navigationView.getHeaderView(0);
        TextView tvTenNguoiDung = headerView.findViewById(R.id.tvTenNguoiDung);
        TextView tvEmail = headerView.findViewById(R.id.tvEmail);

        SharedPreferences sharedPref = getSharedPreferences(TEN_FILE_DANG_NHAP, MODE_PRIVATE);
        String hoTen = sharedPref.getString(KHOA_HO_TEN, TEN_MAC_DINH);
        String email = sharedPref.getString(KHOA_EMAIL, "");

        tvTenNguoiDung.setText("Xin chào, " + hoTen);
        tvEmail.setText(email);
    }
    
    private void thietLapNutDanhMuc() {
        btnTatCa.setOnClickListener(v -> locSanPhamTheoLoai(LOAI_TAT_CA));
        btnGongKinhCan.setOnClickListener(v -> locSanPhamTheoLoai(LOAI_GONG_KINH_CAN));
        btnTrongKinh.setOnClickListener(v -> locSanPhamTheoLoai(LOAI_TRONG_KINH));
        btnKinhRam.setOnClickListener(v -> locSanPhamTheoLoai(LOAI_KINH_RAM));
        btnTrongDoiMau.setOnClickListener(v -> locSanPhamTheoLoai(LOAI_TRONG_DOI_MAU));
    }

    private void taiDanhSachSanPham(String loai) {
        loaiHienTai = loai;
        tvTieuDe.setText(loai);

        if (LOAI_TAT_CA.equals(loai)) {
            danhSachSanPhamGoc = sanPhamDAO.layTatCaSanPham();
        } else {
            danhSachSanPhamGoc = sanPhamDAO.laySanPhamTheoLoai(loai);
        }

        capNhatDanhSachHienThi(new ArrayList<>(danhSachSanPhamGoc));
    }

    private void locSanPhamTheoLoai(String loai) {
        taiDanhSachSanPham(loai);
        edtTimKiem.setText("");
    }

    private void timKiemSanPham(String tuKhoa) {
        if (tuKhoa.isEmpty()) {
            capNhatDanhSachHienThi(new ArrayList<>(danhSachSanPhamGoc));
            return;
        }

        List<SanPham> ketQuaTimKiem = new ArrayList<>();
        String tuKhoaThuong = tuKhoa.toLowerCase();
        for (SanPham sanPham : danhSachSanPhamGoc) {
            if (sanPham.getTenSanPham().toLowerCase().contains(tuKhoaThuong)
                    || sanPham.getThuongHieu().toLowerCase().contains(tuKhoaThuong)) {
                ketQuaTimKiem.add(sanPham);
            }
        }

        capNhatDanhSachHienThi(ketQuaTimKiem);
    }

    private void capNhatDanhSachHienThi(List<SanPham> danhSachMoi) {
        danhSachSanPham = danhSachMoi;
        sanPhamAdapter = new SanPhamAdapter(this, danhSachSanPham);
        rvSanPham.setAdapter(sanPhamAdapter);
    }
    
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        xuLyMenuDieuHuong(item.getItemId());
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void xuLyMenuDieuHuong(int itemId) {
        if (itemId == R.id.nav_trang_chu) {
            locSanPhamTheoLoai(LOAI_TAT_CA);
        } else if (itemId == R.id.nav_gong_kinh_can) {
            locSanPhamTheoLoai(LOAI_GONG_KINH_CAN);
        } else if (itemId == R.id.nav_trong_kinh) {
            locSanPhamTheoLoai(LOAI_TRONG_KINH);
        } else if (itemId == R.id.nav_kinh_ram) {
            locSanPhamTheoLoai(LOAI_KINH_RAM);
        } else if (itemId == R.id.nav_trong_doi_mau) {
            locSanPhamTheoLoai(LOAI_TRONG_DOI_MAU);
        } else if (itemId == R.id.nav_khuyen_mai) {
            locSanPhamTheoLoai(LOAI_KHUYEN_MAI);
        } else if (itemId == R.id.nav_don_hang) {
            moManHinh(DonHangCuaToiActivity.class);
        } else if (itemId == R.id.nav_tai_khoan) {
            moManHinh(TaiKhoanActivity.class);
        } else if (itemId == R.id.nav_dang_xuat) {
            xuLyDangXuat();
        }
    }

    private void xuLyDangXuat() {
        SharedPreferences sharedPref = getSharedPreferences(TEN_FILE_DANG_NHAP, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.clear();
        editor.apply();

        moManHinh(DangNhapActivity.class);
        finish();
    }

    private void moManHinh(Class<?> activityClass) {
        Intent intent = new Intent(TrangChuActivity.this, activityClass);
        startActivity(intent);
    }
    
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        taiDanhSachSanPham(loaiHienTai);
    }
}

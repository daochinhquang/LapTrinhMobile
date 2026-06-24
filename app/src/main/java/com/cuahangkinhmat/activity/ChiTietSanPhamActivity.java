package com.cuahangkinhmat.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.cuahangkinhmat.dao.GioHangDAO;
import com.cuahangkinhmat.dao.SanPhamDAO;
import com.cuahangkinhmat.model.SanPham;
import com.cuahangkinhmat.util.HinhAnhUtils;

import java.text.NumberFormat;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class ChiTietSanPhamActivity extends BaseActivity {
    
    private ImageView imgSanPham;
    private TextView tvTenSanPham, tvThuongHieu, tvLoaiKinh, tvGia, tvMoTa, tvSoLuongTon;
    private EditText edtSoLuong;
    private Button btnThemVaoGio, btnQuayLai;
    
    private SanPhamDAO sanPhamDAO;
    private GioHangDAO gioHangDAO;
    private SanPham sanPham;
    private int maSanPham;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_san_pham);
        
        khoiTao();
        
        maSanPham = getIntent().getIntExtra("maSanPham", 0);
        if (maSanPham > 0) {
            hienThiChiTiet();
        }
        
        btnThemVaoGio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                themVaoGioHang();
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
        imgSanPham = findViewById(R.id.imgSanPham);
        tvTenSanPham = findViewById(R.id.tvTenSanPham);
        tvThuongHieu = findViewById(R.id.tvThuongHieu);
        tvLoaiKinh = findViewById(R.id.tvLoaiKinh);
        tvGia = findViewById(R.id.tvGia);
        tvMoTa = findViewById(R.id.tvMoTa);
        tvSoLuongTon = findViewById(R.id.tvSoLuongTon);
        edtSoLuong = findViewById(R.id.edtSoLuong);
        btnThemVaoGio = findViewById(R.id.btnThemVaoGio);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        sanPhamDAO = new SanPhamDAO(this);
        gioHangDAO = new GioHangDAO(this);
    }
    
    private void hienThiChiTiet() {
        sanPham = sanPhamDAO.laySanPhamTheoMa(maSanPham);
        
        if (sanPham != null) {
            HinhAnhUtils.hienThi(imgSanPham, sanPham.getHinhAnh());
            tvTenSanPham.setText(sanPham.getTenSanPham());
            tvThuongHieu.setText("Thương hiệu: " + sanPham.getThuongHieu());
            tvLoaiKinh.setText("Loại: " + sanPham.getLoaiKinh());
            tvMoTa.setText(sanPham.getMoTa());
            tvSoLuongTon.setText("Còn lại: " + sanPham.getSoLuongTon() + " sản phẩm");
            
            NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
            tvGia.setText(dinhDangTien.format(sanPham.getGia()));
        }
    }
    
    private void themVaoGioHang() {
        String soLuongStr = edtSoLuong.getText().toString().trim();
        
        if (soLuongStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số lượng", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int soLuong = Integer.parseInt(soLuongStr);
        
        if (soLuong <= 0) {
            Toast.makeText(this, "Số lượng phải lớn hơn 0", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (soLuong > sanPham.getSoLuongTon()) {
            Toast.makeText(this, "Số lượng vượt quá tồn kho", Toast.LENGTH_SHORT).show();
            return;
        }
        
        SharedPreferences sharedPref = getSharedPreferences("ThongTinDangNhap", MODE_PRIVATE);
        int maNguoiDung = sharedPref.getInt("maNguoiDung", 0);
        
        long ketQua = gioHangDAO.themVaoGioHang(maNguoiDung, maSanPham, soLuong);
        
        if (ketQua > 0) {
            Toast.makeText(this, "Đã thêm vào giỏ hàng", Toast.LENGTH_SHORT).show();
            edtSoLuong.setText("1");
        } else {
            Toast.makeText(this, "Thêm vào giỏ hàng thất bại", Toast.LENGTH_SHORT).show();
        }
    }
}

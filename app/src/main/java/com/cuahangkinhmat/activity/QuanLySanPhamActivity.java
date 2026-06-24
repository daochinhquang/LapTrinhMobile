package com.cuahangkinhmat.activity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.adapter.QuanLySanPhamAdapter;
import com.cuahangkinhmat.dao.SanPhamDAO;
import com.cuahangkinhmat.model.SanPham;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;

import com.cuahangkinhmat.R;

public class QuanLySanPhamActivity extends BaseActivity {
    private static final String TIEU_DE_THEM_SAN_PHAM = "Thêm Sản Phẩm";
    private static final String TIEU_DE_SUA_SAN_PHAM = "Sửa Sản Phẩm";
    private static final String NHAN_THEM = "Thêm";
    private static final String NHAN_CAP_NHAT = "Cập nhật";
    private static final String NHAN_HUY = "Hủy";
    private static final String THU_MUC_ANH_SAN_PHAM = "hinh_anh_san_pham";
    private static final int CHAT_LUONG_ANH_JPEG = 80;

    private RecyclerView rvSanPham;
    private Button btnThemSanPham, btnQuayLai;

    private SanPhamDAO sanPhamDAO;
    private QuanLySanPhamAdapter adapter;
    private List<SanPham> danhSachSanPham;

    private String duongDanAnhDaChon = "";
    private ImageView imgPreviewDialog;

    private ActivityResultLauncher<Intent> chonAnhLauncher;
    private ActivityResultLauncher<String> xinQuyenLauncher;

    private static class FormSanPhamHolder {
        ImageView imgPreview;
        Button btnChonAnh;
        EditText edtTenSanPham;
        EditText edtMoTa;
        EditText edtGia;
        EditText edtSoLuongTon;
        EditText edtThuongHieu;
        EditText edtLoaiKinh;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_san_pham);
        
        khoiTaoLaunchers();
        khoiTao();
        taiDanhSach();
        
        btnThemSanPham.setOnClickListener(v -> hienThiDialogThemSanPham());
        btnQuayLai.setOnClickListener(v -> finish());
    }
    
    private void khoiTaoLaunchers() {
        // Launcher để chọn ảnh
        chonAnhLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri uriAnh = result.getData().getData();
                    if (uriAnh != null) {
                        duongDanAnhDaChon = luuAnhVaoBoNhoTrong(uriAnh);
                        if (imgPreviewDialog != null && !duongDanAnhDaChon.isEmpty()) {
                            Bitmap bitmap = BitmapFactory.decodeFile(duongDanAnhDaChon);
                            imgPreviewDialog.setImageBitmap(bitmap);
                        }
                    }
                }
            }
        );
        
        // Launcher để xin quyền
        xinQuyenLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            daCapQuyen -> {
                if (daCapQuyen) {
                    moThuVienAnh();
                } else {
                    Toast.makeText(this, "Cần quyền truy cập ảnh để chọn ảnh sản phẩm", Toast.LENGTH_SHORT).show();
                }
            }
        );
    }
    
    private void khoiTao() {
        rvSanPham = findViewById(R.id.rvSanPham);
        btnThemSanPham = findViewById(R.id.btnThemSanPham);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        
        sanPhamDAO = new SanPhamDAO(this);
        rvSanPham.setLayoutManager(new LinearLayoutManager(this));
    }
    
    private void taiDanhSach() {
        danhSachSanPham = sanPhamDAO.layTatCaSanPham();
        adapter = new QuanLySanPhamAdapter(this, danhSachSanPham, new QuanLySanPhamAdapter.SanPhamListener() {
            @Override
            public void onSua(SanPham sanPham) {
                hienThiDialogSuaSanPham(sanPham);
            }

            @Override
            public void onXoa(SanPham sanPham) {
                xoaSanPham(sanPham);
            }
        });
        rvSanPham.setAdapter(adapter);
    }

    private FormSanPhamHolder khoiTaoFormSanPham(View view) {
        FormSanPhamHolder form = new FormSanPhamHolder();
        form.imgPreview = view.findViewById(R.id.imgPreview);
        form.btnChonAnh = view.findViewById(R.id.btnChonAnh);
        form.edtTenSanPham = view.findViewById(R.id.edtTenSanPham);
        form.edtMoTa = view.findViewById(R.id.edtMoTa);
        form.edtGia = view.findViewById(R.id.edtGia);
        form.edtSoLuongTon = view.findViewById(R.id.edtSoLuongTon);
        form.edtThuongHieu = view.findViewById(R.id.edtThuongHieu);
        form.edtLoaiKinh = view.findViewById(R.id.edtLoaiKinh);
        return form;
    }

    private void ganSuKienChonAnh(FormSanPhamHolder form) {
        imgPreviewDialog = form.imgPreview;
        form.btnChonAnh.setOnClickListener(v -> kiemTraVaChonAnh());
    }

    private void dienThongTinSanPhamLenForm(FormSanPhamHolder form, SanPham sanPham) {
        form.edtTenSanPham.setText(sanPham.getTenSanPham());
        form.edtMoTa.setText(sanPham.getMoTa());
        form.edtGia.setText(String.valueOf(sanPham.getGia()));
        form.edtSoLuongTon.setText(String.valueOf(sanPham.getSoLuongTon()));
        form.edtThuongHieu.setText(sanPham.getThuongHieu());
        form.edtLoaiKinh.setText(sanPham.getLoaiKinh());
    }

    private void hienThiAnhDaChon() {
        if (imgPreviewDialog != null && !duongDanAnhDaChon.isEmpty() && new File(duongDanAnhDaChon).exists()) {
            Bitmap bitmap = BitmapFactory.decodeFile(duongDanAnhDaChon);
            imgPreviewDialog.setImageBitmap(bitmap);
        }
    }

    private boolean duLieuBatBuocHopLe(String tenSanPham, String giaStr) {
        return !tenSanPham.isEmpty() && !giaStr.isEmpty();
    }

    private SanPham taoSanPhamTuForm(FormSanPhamHolder form) {
        SanPham sanPham = new SanPham();
        sanPham.setTenSanPham(form.edtTenSanPham.getText().toString().trim());
        sanPham.setMoTa(form.edtMoTa.getText().toString().trim());
        sanPham.setGia(Double.parseDouble(form.edtGia.getText().toString().trim()));

        String soLuongStr = form.edtSoLuongTon.getText().toString().trim();
        sanPham.setSoLuongTon(soLuongStr.isEmpty() ? 0 : Integer.parseInt(soLuongStr));
        sanPham.setThuongHieu(form.edtThuongHieu.getText().toString().trim());
        sanPham.setLoaiKinh(form.edtLoaiKinh.getText().toString().trim());
        sanPham.setHinhAnh(duongDanAnhDaChon);
        return sanPham;
    }

    private void capNhatSanPhamTuForm(SanPham sanPham, FormSanPhamHolder form) {
        sanPham.setTenSanPham(form.edtTenSanPham.getText().toString().trim());
        sanPham.setMoTa(form.edtMoTa.getText().toString().trim());
        sanPham.setGia(Double.parseDouble(form.edtGia.getText().toString().trim()));
        sanPham.setSoLuongTon(Integer.parseInt(form.edtSoLuongTon.getText().toString().trim()));
        sanPham.setThuongHieu(form.edtThuongHieu.getText().toString().trim());
        sanPham.setLoaiKinh(form.edtLoaiKinh.getText().toString().trim());
        sanPham.setHinhAnh(duongDanAnhDaChon);
    }
    
    private void hienThiDialogThemSanPham() {
        duongDanAnhDaChon = "";
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_san_pham, null);
        FormSanPhamHolder form = khoiTaoFormSanPham(view);

        ganSuKienChonAnh(form);

        builder.setView(view)
                .setTitle(TIEU_DE_THEM_SAN_PHAM)
                .setPositiveButton(NHAN_THEM, (dialog, which) -> {
                    String tenSanPham = form.edtTenSanPham.getText().toString().trim();
                    String giaStr = form.edtGia.getText().toString().trim();

                    if (!duLieuBatBuocHopLe(tenSanPham, giaStr)) {
                        Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    SanPham sanPham = taoSanPhamTuForm(form);
                    long ketQua = sanPhamDAO.themSanPham(sanPham);
                    if (ketQua > 0) {
                        Toast.makeText(this, "Thêm sản phẩm thành công", Toast.LENGTH_SHORT).show();
                        taiDanhSach();
                    } else {
                        Toast.makeText(this, "Thêm sản phẩm thất bại", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(NHAN_HUY, null)
                .show();
    }
    
    private void hienThiDialogSuaSanPham(SanPham sanPham) {
        duongDanAnhDaChon = sanPham.getHinhAnh();
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_san_pham, null);
        FormSanPhamHolder form = khoiTaoFormSanPham(view);

        ganSuKienChonAnh(form);
        dienThongTinSanPhamLenForm(form, sanPham);
        hienThiAnhDaChon();

        builder.setView(view)
                .setTitle(TIEU_DE_SUA_SAN_PHAM)
                .setPositiveButton(NHAN_CAP_NHAT, (dialog, which) -> {
                    capNhatSanPhamTuForm(sanPham, form);

                    int ketQua = sanPhamDAO.capNhatSanPham(sanPham);
                    if (ketQua > 0) {
                        Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                        taiDanhSach();
                    } else {
                        Toast.makeText(this, "Cập nhật thất bại", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(NHAN_HUY, null)
                .show();
    }
    
    private void xoaSanPham(SanPham sanPham) {
        new AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc muốn xóa sản phẩm này?")
            .setPositiveButton("Xóa", (dialog, which) -> {
                int ketQua = sanPhamDAO.xoaSanPham(sanPham.getMaSanPham());
                if (ketQua > 0) {
                    Toast.makeText(this, "Xóa thành công", Toast.LENGTH_SHORT).show();
                    taiDanhSach();
                } else {
                    Toast.makeText(this, "Xóa thất bại", Toast.LENGTH_SHORT).show();
                }
            })
            .setNegativeButton("Hủy", null)
            .show();
    }
    
    private void kiemTraVaChonAnh() {
        String quyenCanXin = layQuyenDocAnh();
        if (ContextCompat.checkSelfPermission(this, quyenCanXin) == PackageManager.PERMISSION_GRANTED) {
            moThuVienAnh();
        } else {
            xinQuyenLauncher.launch(quyenCanXin);
        }
    }

    private String layQuyenDocAnh() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return Manifest.permission.READ_MEDIA_IMAGES;
        }
        return Manifest.permission.READ_EXTERNAL_STORAGE;
    }
    
    private void moThuVienAnh() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        chonAnhLauncher.launch(intent);
    }
    
    private File layThuMucAnhSanPham() {
        File thuMucAnh = new File(getFilesDir(), THU_MUC_ANH_SAN_PHAM);
        if (!thuMucAnh.exists()) {
            thuMucAnh.mkdirs();
        }
        return thuMucAnh;
    }

    private String taoTenFileAnh() {
        return "sp_" + System.currentTimeMillis() + ".jpg";
    }

    private String luuAnhVaoBoNhoTrong(Uri uriAnh) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uriAnh);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);

            File fileAnh = new File(layThuMucAnhSanPham(), taoTenFileAnh());
            FileOutputStream outputStream = new FileOutputStream(fileAnh);
            bitmap.compress(Bitmap.CompressFormat.JPEG, CHAT_LUONG_ANH_JPEG, outputStream);
            outputStream.flush();
            outputStream.close();

            Toast.makeText(this, "Đã chọn ảnh thành công", Toast.LENGTH_SHORT).show();
            return fileAnh.getAbsolutePath();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi khi lưu ảnh: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            return "";
        }
    }
}

package com.cuahangkinhmat.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.model.SanPham;

import java.io.File;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class QuanLySanPhamAdapter extends RecyclerView.Adapter<QuanLySanPhamAdapter.SanPhamViewHolder> {
    
    private Context context;
    private List<SanPham> danhSachSanPham;
    private SanPhamListener listener;

    public interface SanPhamListener {
        void onSua(SanPham sanPham);
        void onXoa(SanPham sanPham);
    }

    public QuanLySanPhamAdapter(Context context, List<SanPham> danhSachSanPham, SanPhamListener listener) {
        this.context = context;
        this.danhSachSanPham = danhSachSanPham;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SanPhamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_quan_ly_san_pham, parent, false);
        return new SanPhamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SanPhamViewHolder holder, int position) {
        SanPham sanPham = danhSachSanPham.get(position);
        
        holder.tvTenSanPham.setText(sanPham.getTenSanPham());
        holder.tvThuongHieu.setText(sanPham.getThuongHieu());
        holder.tvLoaiKinh.setText(sanPham.getLoaiKinh());
        holder.tvSoLuongTon.setText("Tồn kho: " + sanPham.getSoLuongTon());
        
        NumberFormat dinhDangTien = NumberFormat.getInstance(new Locale("vi", "VN"));
        holder.tvGia.setText(dinhDangTien.format(sanPham.getGia()) + "₫");
        
        // Hiển thị ảnh sản phẩm
        String duongDanAnh = sanPham.getHinhAnh();
        if (duongDanAnh != null && !duongDanAnh.isEmpty() && new File(duongDanAnh).exists()) {
            Bitmap bitmap = BitmapFactory.decodeFile(duongDanAnh);
            holder.imgSanPham.setImageBitmap(bitmap);
        } else {
            holder.imgSanPham.setImageResource(R.mipmap.ic_launcher);
        }
        
        holder.btnSua.setOnClickListener(v -> listener.onSua(sanPham));
        holder.btnXoa.setOnClickListener(v -> listener.onXoa(sanPham));
    }

    @Override
    public int getItemCount() {
        return danhSachSanPham != null ? danhSachSanPham.size() : 0;
    }

    static class SanPhamViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSanPham;
        TextView tvTenSanPham, tvThuongHieu, tvLoaiKinh, tvGia, tvSoLuongTon;
        Button btnSua, btnXoa;

        public SanPhamViewHolder(@NonNull View itemView) {
            super(itemView);
            imgSanPham = itemView.findViewById(R.id.imgSanPham);
            tvTenSanPham = itemView.findViewById(R.id.tvTenSanPham);
            tvThuongHieu = itemView.findViewById(R.id.tvThuongHieu);
            tvLoaiKinh = itemView.findViewById(R.id.tvLoaiKinh);
            tvGia = itemView.findViewById(R.id.tvGia);
            tvSoLuongTon = itemView.findViewById(R.id.tvSoLuongTon);
            btnSua = itemView.findViewById(R.id.btnSua);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }
}

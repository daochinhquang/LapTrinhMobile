package com.cuahangkinhmat.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.activity.ChiTietSanPhamActivity;
import com.cuahangkinhmat.model.SanPham;
import com.cuahangkinhmat.util.HinhAnhUtils;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class SanPhamAdapter extends RecyclerView.Adapter<SanPhamAdapter.SanPhamViewHolder> {
    
    private Context context;
    private List<SanPham> danhSachSanPham;

    public SanPhamAdapter(Context context, List<SanPham> danhSachSanPham) {
        this.context = context;
        this.danhSachSanPham = danhSachSanPham;
    }

    @NonNull
    @Override
    public SanPhamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_san_pham, parent, false);
        return new SanPhamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SanPhamViewHolder holder, int position) {
        SanPham sanPham = danhSachSanPham.get(position);
        
        holder.tvTenSanPham.setText(sanPham.getTenSanPham());
        holder.tvThuongHieu.setText(sanPham.getThuongHieu());
        
        // Định dạng giá tiền
        NumberFormat dinhDangTien = NumberFormat.getInstance(new Locale("vi", "VN"));
        holder.tvGia.setText(dinhDangTien.format(sanPham.getGia()) + "₫");
        
        // Hiển thị số lượng tồn
        if (holder.tvSoLuong != null) {
            holder.tvSoLuong.setText("Còn: " + sanPham.getSoLuongTon());
        }
        
        // Hiển thị ảnh sản phẩm
        HinhAnhUtils.hienThi(holder.imgSanPham, sanPham.getHinhAnh());
        
        // Xử lý click vào item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ChiTietSanPhamActivity.class);
                intent.putExtra("maSanPham", sanPham.getMaSanPham());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return danhSachSanPham != null ? danhSachSanPham.size() : 0;
    }

    public void capNhatDanhSach(List<SanPham> danhSachMoi) {
        this.danhSachSanPham = danhSachMoi;
        notifyDataSetChanged();
    }

    static class SanPhamViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSanPham;
        TextView tvTenSanPham, tvThuongHieu, tvGia, tvSoLuong;

        public SanPhamViewHolder(@NonNull View itemView) {
            super(itemView);
            imgSanPham = itemView.findViewById(R.id.imgSanPham);
            tvTenSanPham = itemView.findViewById(R.id.tvTenSanPham);
            tvThuongHieu = itemView.findViewById(R.id.tvThuongHieu);
            tvGia = itemView.findViewById(R.id.tvGia);
            tvSoLuong = itemView.findViewById(R.id.tvSoLuong);
        }
    }
}

package com.cuahangkinhmat.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.model.ChiTietDonHang;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class ChiTietDonHangAdapter extends RecyclerView.Adapter<ChiTietDonHangAdapter.ChiTietViewHolder> {
    
    private Context context;
    private List<ChiTietDonHang> danhSachChiTiet;

    public ChiTietDonHangAdapter(Context context, List<ChiTietDonHang> danhSachChiTiet) {
        this.context = context;
        this.danhSachChiTiet = danhSachChiTiet;
    }

    @NonNull
    @Override
    public ChiTietViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chi_tiet_don_hang, parent, false);
        return new ChiTietViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChiTietViewHolder holder, int position) {
        ChiTietDonHang chiTiet = danhSachChiTiet.get(position);
        
        holder.tvTenSanPham.setText(chiTiet.getSanPham().getTenSanPham());
        holder.tvSoLuong.setText("x" + chiTiet.getSoLuong());
        
        NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        holder.tvDonGia.setText(dinhDangTien.format(chiTiet.getDonGia()));
        holder.tvThanhTien.setText(dinhDangTien.format(chiTiet.tinhThanhTien()));
    }

    @Override
    public int getItemCount() {
        return danhSachChiTiet != null ? danhSachChiTiet.size() : 0;
    }

    static class ChiTietViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSanPham;
        TextView tvTenSanPham, tvSoLuong, tvDonGia, tvThanhTien;

        public ChiTietViewHolder(@NonNull View itemView) {
            super(itemView);
            imgSanPham = itemView.findViewById(R.id.imgSanPham);
            tvTenSanPham = itemView.findViewById(R.id.tvTenSanPham);
            tvSoLuong = itemView.findViewById(R.id.tvSoLuong);
            tvDonGia = itemView.findViewById(R.id.tvDonGia);
            tvThanhTien = itemView.findViewById(R.id.tvThanhTien);
        }
    }
}

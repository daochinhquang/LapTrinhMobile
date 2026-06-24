package com.cuahangkinhmat.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.activity.ChiTietDonHangActivity;
import com.cuahangkinhmat.model.DonHang;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class DonHangAdapter extends RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder> {
    
    private Context context;
    private List<DonHang> danhSachDonHang;
    private boolean laAdmin;

    public DonHangAdapter(Context context, List<DonHang> danhSachDonHang, boolean laAdmin) {
        this.context = context;
        this.danhSachDonHang = danhSachDonHang;
        this.laAdmin = laAdmin;
    }

    @NonNull
    @Override
    public DonHangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_don_hang, parent, false);
        return new DonHangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonHangViewHolder holder, int position) {
        DonHang donHang = danhSachDonHang.get(position);
        
        holder.tvMaDonHang.setText("Đơn hàng #" + donHang.getMaDonHang());
        holder.tvNgayDat.setText(donHang.getNgayDat());
        holder.tvTrangThai.setText(donHang.getTrangThai().toUpperCase());
        
        NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        holder.tvTongTien.setText(dinhDangTien.format(donHang.getTongTien()));
        
        // Đổi màu trạng thái
        switch (donHang.getTrangThai()) {
            case "cho xac nhan":
                holder.tvTrangThai.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
                break;
            case "dang giao":
                holder.tvTrangThai.setTextColor(context.getResources().getColor(android.R.color.holo_blue_dark));
                break;
            case "hoan thanh":
                holder.tvTrangThai.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
                break;
            case "huy":
                holder.tvTrangThai.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
                break;
        }
        
        // Click để xem chi tiết
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ChiTietDonHangActivity.class);
                intent.putExtra("maDonHang", donHang.getMaDonHang());
                intent.putExtra("laAdmin", laAdmin);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return danhSachDonHang != null ? danhSachDonHang.size() : 0;
    }

    static class DonHangViewHolder extends RecyclerView.ViewHolder {
        TextView tvMaDonHang, tvNgayDat, tvTongTien, tvTrangThai;

        public DonHangViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMaDonHang = itemView.findViewById(R.id.tvMaDonHang);
            tvNgayDat = itemView.findViewById(R.id.tvNgayDat);
            tvTongTien = itemView.findViewById(R.id.tvTongTien);
            tvTrangThai = itemView.findViewById(R.id.tvTrangThai);
        }
    }
}

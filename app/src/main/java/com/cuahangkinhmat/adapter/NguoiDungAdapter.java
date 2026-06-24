package com.cuahangkinhmat.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.model.NguoiDung;

import java.util.List;

import com.cuahangkinhmat.R;

public class NguoiDungAdapter extends RecyclerView.Adapter<NguoiDungAdapter.NguoiDungViewHolder> {
    
    private Context context;
    private List<NguoiDung> danhSachNguoiDung;

    public NguoiDungAdapter(Context context, List<NguoiDung> danhSachNguoiDung) {
        this.context = context;
        this.danhSachNguoiDung = danhSachNguoiDung;
    }

    @NonNull
    @Override
    public NguoiDungViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_nguoi_dung, parent, false);
        return new NguoiDungViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NguoiDungViewHolder holder, int position) {
        NguoiDung nguoiDung = danhSachNguoiDung.get(position);
        
        holder.tvHoTen.setText(nguoiDung.getHoTen());
        holder.tvTenDangNhap.setText("@" + nguoiDung.getTenDangNhap());
        holder.tvEmail.setText(nguoiDung.getEmail());
        holder.tvSoDienThoai.setText(nguoiDung.getSoDienThoai());
        holder.tvLoaiTaiKhoan.setText(nguoiDung.getLoaiTaiKhoan().toUpperCase());
        
        if (nguoiDung.laAdmin()) {
            holder.tvLoaiTaiKhoan.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        } else {
            holder.tvLoaiTaiKhoan.setTextColor(context.getResources().getColor(android.R.color.holo_blue_dark));
        }
    }

    @Override
    public int getItemCount() {
        return danhSachNguoiDung != null ? danhSachNguoiDung.size() : 0;
    }

    static class NguoiDungViewHolder extends RecyclerView.ViewHolder {
        TextView tvHoTen, tvTenDangNhap, tvEmail, tvSoDienThoai, tvLoaiTaiKhoan;

        public NguoiDungViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHoTen = itemView.findViewById(R.id.tvHoTen);
            tvTenDangNhap = itemView.findViewById(R.id.tvTenDangNhap);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvSoDienThoai = itemView.findViewById(R.id.tvSoDienThoai);
            tvLoaiTaiKhoan = itemView.findViewById(R.id.tvLoaiTaiKhoan);
        }
    }
}

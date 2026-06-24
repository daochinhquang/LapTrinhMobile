package com.cuahangkinhmat.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cuahangkinhmat.dao.GioHangDAO;
import com.cuahangkinhmat.model.GioHang;
import com.cuahangkinhmat.util.HinhAnhUtils;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import com.cuahangkinhmat.R;

public class GioHangAdapter extends RecyclerView.Adapter<GioHangAdapter.GioHangViewHolder> {
    
    private Context context;
    private List<GioHang> danhSachGioHang;
    private GioHangDAO gioHangDAO;
    private GioHangListener listener;

    public interface GioHangListener {
        void onCapNhatSoLuong();
        void onXoa();
    }

    public GioHangAdapter(Context context, List<GioHang> danhSachGioHang, GioHangListener listener) {
        this.context = context;
        this.danhSachGioHang = danhSachGioHang;
        this.listener = listener;
        this.gioHangDAO = new GioHangDAO(context);
    }

    @NonNull
    @Override
    public GioHangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_gio_hang, parent, false);
        return new GioHangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GioHangViewHolder holder, int position) {
        GioHang gioHang = danhSachGioHang.get(position);

        HinhAnhUtils.hienThi(holder.imgSanPham, gioHang.getSanPham().getHinhAnh());
        holder.tvTenSanPham.setText(gioHang.getSanPham().getTenSanPham());
        holder.tvThuongHieu.setText(gioHang.getSanPham().getThuongHieu());
        holder.edtSoLuong.setText(String.valueOf(gioHang.getSoLuong()));
        
        NumberFormat dinhDangTien = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        holder.tvDonGia.setText(dinhDangTien.format(gioHang.getSanPham().getGia()));
        holder.tvThanhTien.setText(dinhDangTien.format(gioHang.tinhThanhTien()));
        
        // Cập nhật số lượng
        holder.btnCapNhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String soLuongStr = holder.edtSoLuong.getText().toString().trim();
                if (!soLuongStr.isEmpty()) {
                    int soLuongMoi = Integer.parseInt(soLuongStr);
                    if (soLuongMoi > 0 && soLuongMoi <= gioHang.getSanPham().getSoLuongTon()) {
                        gioHangDAO.capNhatSoLuong(gioHang.getMaGioHang(), soLuongMoi);
                        gioHang.setSoLuong(soLuongMoi);
                        holder.tvThanhTien.setText(dinhDangTien.format(gioHang.tinhThanhTien()));
                        listener.onCapNhatSoLuong();
                        Toast.makeText(context, "Đã cập nhật số lượng", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(context, "Số lượng không hợp lệ", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        
        // Xóa khỏi giỏ hàng
        holder.btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gioHangDAO.xoaKhoiGioHang(gioHang.getMaGioHang());
                danhSachGioHang.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, danhSachGioHang.size());
                listener.onXoa();
                Toast.makeText(context, "Đã xóa khỏi giỏ hàng", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return danhSachGioHang != null ? danhSachGioHang.size() : 0;
    }

    static class GioHangViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSanPham;
        TextView tvTenSanPham, tvThuongHieu, tvDonGia, tvThanhTien;
        EditText edtSoLuong;
        Button btnCapNhat, btnXoa;

        public GioHangViewHolder(@NonNull View itemView) {
            super(itemView);
            imgSanPham = itemView.findViewById(R.id.imgSanPham);
            tvTenSanPham = itemView.findViewById(R.id.tvTenSanPham);
            tvThuongHieu = itemView.findViewById(R.id.tvThuongHieu);
            tvDonGia = itemView.findViewById(R.id.tvDonGia);
            tvThanhTien = itemView.findViewById(R.id.tvThanhTien);
            edtSoLuong = itemView.findViewById(R.id.edtSoLuong);
            btnCapNhat = itemView.findViewById(R.id.btnCapNhat);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }
}

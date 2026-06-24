# Giải thích bài làm app Cửa Hàng Kính Mắt

Thư mục này dùng để giải thích cách hoạt động của ứng dụng và ý nghĩa các phần code chính trong bài.

Ứng dụng được viết bằng Android Java, giao diện XML, lưu dữ liệu bằng SQLite cục bộ trên thiết bị hoặc emulator.

## Các file nên đọc theo thứ tự

1. `01_tong_quan_ung_dung.md`: giới thiệu app làm gì, có những màn hình nào.
2. `02_cau_truc_thu_muc.md`: giải thích cấu trúc thư mục code.
3. `03_database_sqlite.md`: giải thích database SQLite, bảng dữ liệu và ý nghĩa từng bảng.
4. `04_luong_chuc_nang.md`: giải thích luồng đăng nhập, mua hàng, quản lý.
5. `05_giai_thich_code_chinh.md`: giải thích ý nghĩa các lớp Java quan trọng.
6. `06_giao_dien_layout.md`: giải thích các file XML giao diện.
7. `07_huong_dan_chay_va_kiem_tra.md`: cách chạy app, tài khoản mẫu, cách xem SQLite.

## Tài khoản admin mặc định

```text
Tên đăng nhập: admin
Mật khẩu: admin123
```

## Database

Tên database SQLite:

```text
CuaHangKinhMat.db
```

Các bảng chính:

```text
NguoiDung
SanPham
DonHang
ChiTietDonHang
GioHang
```


# 01. Tổng quan ứng dụng

## Mục đích

Ứng dụng mô phỏng một cửa hàng bán kính mắt. Người dùng có thể xem sản phẩm, xem chi tiết sản phẩm, thêm vào giỏ hàng và đặt hàng. Admin có thể quản lý sản phẩm, quản lý đơn hàng, quản lý người dùng và xem thống kê.

## Công nghệ sử dụng

- Ngôn ngữ: Java.
- Giao diện: XML layout.
- Lưu dữ liệu: SQLite.
- Danh sách: RecyclerView.
- Giao diện thẻ sản phẩm: CardView.
- Theme: MaterialComponents.

## Các nhóm màn hình

### Nhóm người dùng

- `DangNhapActivity`: đăng nhập.
- `DangKyActivity`: đăng ký tài khoản.
- `TrangChuActivity`: trang chủ hiển thị danh sách sản phẩm.
- `ChiTietSanPhamActivity`: xem chi tiết một sản phẩm.
- `GioHangActivity`: xem giỏ hàng và đặt hàng.
- `DonHangCuaToiActivity`: xem đơn hàng của người đang đăng nhập.
- `TaiKhoanActivity`: xem thông tin tài khoản.

### Nhóm admin

- `AdminActivity`: màn hình chính của admin.
- `QuanLySanPhamActivity`: thêm, sửa, xóa sản phẩm.
- `QuanLyDonHangActivity`: xem và cập nhật đơn hàng.
- `QuanLyNguoiDungActivity`: xem danh sách người dùng.
- `ThongKeActivity`: thống kê doanh thu, số đơn, số sản phẩm.

## Cách hoạt động tổng quát

1. Người dùng mở app, màn hình đầu tiên là đăng nhập.
2. Nếu chưa có tài khoản thì chuyển sang đăng ký.
3. Sau khi đăng nhập:
   - Nếu là tài khoản thường thì vào trang chủ mua hàng.
   - Nếu là admin thì có thể vào trang quản trị.
4. Dữ liệu được đọc và ghi thông qua các lớp DAO.
5. DAO làm việc với SQLite thông qua `DatabaseHelper`.


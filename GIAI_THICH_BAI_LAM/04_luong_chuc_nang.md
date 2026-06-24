# 04. Luồng chức năng

## 1. Luồng đăng nhập

```text
DangNhapActivity
-> nhập tên đăng nhập và mật khẩu
-> gọi NguoiDungDAO để kiểm tra tài khoản
-> nếu đúng thì chuyển màn hình
```

Nếu tài khoản là admin:

```text
DangNhapActivity -> AdminActivity
```

Nếu tài khoản là người dùng:

```text
DangNhapActivity -> TrangChuActivity
```

## 2. Luồng đăng ký

```text
DangKyActivity
-> nhập thông tin tài khoản
-> kiểm tra dữ liệu nhập
-> gọi NguoiDungDAO để thêm người dùng
-> quay lại đăng nhập
```

## 3. Luồng xem và mua sản phẩm

```text
TrangChuActivity
-> SanPhamDAO lấy danh sách sản phẩm từ SQLite
-> SanPhamAdapter hiển thị lên RecyclerView
-> bấm vào sản phẩm
-> ChiTietSanPhamActivity
```

Trong màn chi tiết:

```text
Người dùng chọn số lượng
-> bấm thêm vào giỏ hàng
-> GioHangDAO lưu vào bảng GioHang
```

## 4. Luồng giỏ hàng và đặt hàng

```text
GioHangActivity
-> GioHangDAO lấy sản phẩm trong giỏ
-> GioHangAdapter hiển thị danh sách
-> người dùng đặt hàng
-> DonHangDAO tạo dòng trong bảng DonHang
-> DonHangDAO tạo dòng trong bảng ChiTietDonHang
-> cập nhật số lượng tồn sản phẩm
-> xóa giỏ hàng
```

## 5. Luồng quản lý sản phẩm của admin

```text
AdminActivity
-> QuanLySanPhamActivity
-> SanPhamDAO lấy danh sách sản phẩm
-> QuanLySanPhamAdapter hiển thị danh sách
```

Admin có thể:

- Thêm sản phẩm.
- Sửa sản phẩm.
- Xóa sản phẩm.
- Chọn ảnh sản phẩm.

Khi admin thao tác, Activity sẽ gọi `SanPhamDAO` để cập nhật bảng `SanPham`.

## 6. Luồng quản lý đơn hàng

```text
AdminActivity
-> QuanLyDonHangActivity
-> DonHangDAO lấy danh sách đơn hàng
-> DonHangAdapter hiển thị danh sách
```

Admin có thể xem chi tiết đơn hàng và cập nhật trạng thái đơn hàng.

## 7. Luồng thống kê

```text
AdminActivity
-> ThongKeActivity
-> gọi các DAO để lấy số liệu
-> hiển thị tổng số sản phẩm, đơn hàng, doanh thu
```


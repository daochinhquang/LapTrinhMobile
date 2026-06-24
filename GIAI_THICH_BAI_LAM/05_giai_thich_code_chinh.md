# 05. Giải thích code chính

## `AndroidManifest.xml`

File này khai báo các màn hình Activity của app.

Màn hình chạy đầu tiên là:

```text
DangNhapActivity
```

Vì trong `AndroidManifest.xml`, Activity này có:

```xml
<action android:name="android.intent.action.MAIN" />
<category android:name="android.intent.category.LAUNCHER" />
```

Điều đó có nghĩa là khi bấm icon app, Android sẽ mở màn hình đăng nhập trước.

## `DatabaseHelper.java`

Đây là file quan trọng nhất về database.

Các hàm chính:

```text
onCreate()
onUpgrade()
taoBangNguoiDung()
taoBangSanPham()
taoBangDonHang()
taoBangChiTietDonHang()
taoBangGioHang()
```

Ý nghĩa:

- `onCreate()`: chạy khi database được tạo lần đầu.
- `onUpgrade()`: chạy khi tăng version database.
- Các hàm `taoBang...`: tạo bảng bằng SQL.

## Các lớp Model

### `SanPham.java`

Đại diện cho một sản phẩm kính mắt.

Thông tin thường có:

```text
maSanPham
tenSanPham
moTa
gia
soLuongTon
thuongHieu
loaiKinh
hinhAnh
```

### `NguoiDung.java`

Đại diện cho một tài khoản người dùng.

Thông tin thường có:

```text
maNguoiDung
tenDangNhap
matKhau
hoTen
email
soDienThoai
diaChi
loaiTaiKhoan
```

### `DonHang.java`

Đại diện cho một đơn hàng.

Thông tin thường có:

```text
maDonHang
maNguoiDung
ngayDat
tongTien
trangThai
diaChiGiao
```

### `GioHang.java`

Đại diện cho một dòng sản phẩm trong giỏ hàng.

### `ChiTietDonHang.java`

Đại diện cho một sản phẩm cụ thể nằm trong một đơn hàng.

## Các lớp DAO

DAO là nơi viết code làm việc với SQLite.

### `NguoiDungDAO.java`

Dùng cho đăng nhập, đăng ký và quản lý người dùng.

Ví dụ chức năng:

- Kiểm tra đăng nhập.
- Thêm tài khoản.
- Lấy thông tin người dùng.
- Lấy danh sách người dùng.

### `SanPhamDAO.java`

Dùng cho sản phẩm.

Ví dụ chức năng:

- Lấy danh sách sản phẩm.
- Tìm kiếm sản phẩm.
- Thêm sản phẩm.
- Sửa sản phẩm.
- Xóa sản phẩm.

### `GioHangDAO.java`

Dùng cho giỏ hàng.

Ví dụ chức năng:

- Thêm sản phẩm vào giỏ hàng.
- Lấy danh sách giỏ hàng.
- Cập nhật số lượng.
- Xóa sản phẩm khỏi giỏ hàng.

### `DonHangDAO.java`

Dùng cho đơn hàng.

Ví dụ chức năng:

- Tạo đơn hàng.
- Lưu chi tiết đơn hàng.
- Lấy danh sách đơn hàng.
- Cập nhật trạng thái đơn hàng.

## Các lớp Adapter

Adapter giúp đưa dữ liệu từ danh sách Java lên RecyclerView.

Ví dụ:

```text
SanPhamAdapter
```

Nhận `ArrayList<SanPham>`, sau đó hiển thị từng sản phẩm bằng file layout `item_san_pham.xml`.

Các hàm thường gặp trong Adapter:

```text
onCreateViewHolder()
onBindViewHolder()
getItemCount()
```

Ý nghĩa:

- `onCreateViewHolder()`: tạo giao diện cho một dòng item.
- `onBindViewHolder()`: gán dữ liệu vào item.
- `getItemCount()`: trả về số lượng item.

## Các lớp Activity

Activity là màn hình.

Các bước thường có trong một Activity:

```text
1. setContentView(...)
2. findViewById(...)
3. khởi tạo DAO
4. lấy dữ liệu
5. gắn sự kiện cho nút bấm
6. hiển thị dữ liệu lên giao diện
```

Ví dụ:

```text
TrangChuActivity
```

Làm nhiệm vụ lấy danh sách sản phẩm từ `SanPhamDAO`, đưa vào `SanPhamAdapter`, rồi hiển thị lên RecyclerView.


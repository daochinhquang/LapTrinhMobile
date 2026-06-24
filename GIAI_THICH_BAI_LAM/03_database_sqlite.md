# 03. Database SQLite

Ứng dụng dùng SQLite để lưu dữ liệu cục bộ. Database được tạo bởi file:

```text
app/src/main/java/com/cuahangkinhmat/database/DatabaseHelper.java
```

Tên database:

```text
CuaHangKinhMat.db
```

Phiên bản database:

```text
PHIEN_BAN = 2
```

## Vai trò của `DatabaseHelper`

`DatabaseHelper` kế thừa `SQLiteOpenHelper`.

Nhiệm vụ chính:

- Tạo database khi app chạy lần đầu.
- Tạo các bảng bằng câu lệnh `CREATE TABLE`.
- Thêm tài khoản admin mặc định.
- Thêm dữ liệu mẫu sản phẩm.
- Xóa và tạo lại bảng khi nâng version database.

## Các bảng trong database

### 1. Bảng `NguoiDung`

Dùng để lưu tài khoản.

Các cột chính:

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

`loaiTaiKhoan` phân biệt admin và người dùng thường.

### 2. Bảng `SanPham`

Dùng để lưu sản phẩm kính mắt.

Các cột chính:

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

`hinhAnh` lưu đường dẫn ảnh sản phẩm. Nếu chưa chọn ảnh thì có thể để rỗng.

### 3. Bảng `GioHang`

Dùng để lưu sản phẩm người dùng đã thêm vào giỏ hàng.

Các cột chính:

```text
maGioHang
maNguoiDung
maSanPham
soLuong
```

Mỗi dòng là một sản phẩm trong giỏ hàng của một người dùng.

### 4. Bảng `DonHang`

Dùng để lưu thông tin đơn hàng.

Các cột chính:

```text
maDonHang
maNguoiDung
ngayDat
tongTien
trangThai
diaChiGiao
```

`trangThai` có thể là chờ xác nhận, đang giao, hoàn thành hoặc hủy.

### 5. Bảng `ChiTietDonHang`

Dùng để lưu chi tiết từng sản phẩm trong một đơn hàng.

Các cột chính:

```text
maChiTiet
maDonHang
maSanPham
soLuong
donGia
```

Một đơn hàng có thể có nhiều dòng chi tiết đơn hàng.

## Quan hệ giữa các bảng

```text
NguoiDung 1 - n DonHang
DonHang 1 - n ChiTietDonHang
SanPham 1 - n ChiTietDonHang
NguoiDung 1 - n GioHang
SanPham 1 - n GioHang
```

Nói đơn giản:

- Một người dùng có thể có nhiều đơn hàng.
- Một đơn hàng có thể có nhiều sản phẩm.
- Một sản phẩm có thể xuất hiện trong nhiều đơn hàng.
- Giỏ hàng dùng để lưu sản phẩm trước khi đặt hàng.


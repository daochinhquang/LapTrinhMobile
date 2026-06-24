# 06. Giao diện và layout XML

Giao diện của app nằm trong:

```text
app/src/main/res/layout
```

## Layout màn hình chính

### `activity_dang_nhap.xml`

Giao diện đăng nhập. Có ô nhập tài khoản, mật khẩu và nút đăng nhập.

Liên kết với:

```text
DangNhapActivity.java
```

### `activity_dang_ky.xml`

Giao diện đăng ký tài khoản.

Liên kết với:

```text
DangKyActivity.java
```

### `activity_trang_chu.xml`

Giao diện trang chủ người dùng. Hiển thị danh sách sản phẩm bằng RecyclerView.

Liên kết với:

```text
TrangChuActivity.java
```

### `activity_chi_tiet_san_pham.xml`

Giao diện chi tiết sản phẩm. Hiển thị ảnh, tên, mô tả, giá, tồn kho và nút thêm vào giỏ hàng.

Liên kết với:

```text
ChiTietSanPhamActivity.java
```

### `activity_gio_hang.xml`

Giao diện giỏ hàng. Hiển thị các sản phẩm đã chọn và nút đặt hàng.

Liên kết với:

```text
GioHangActivity.java
```

### `activity_admin.xml`

Giao diện chính dành cho admin.

Liên kết với:

```text
AdminActivity.java
```

### `activity_quan_ly_san_pham.xml`

Giao diện quản lý sản phẩm dành cho admin.

Liên kết với:

```text
QuanLySanPhamActivity.java
```

### `activity_quan_ly_don_hang.xml`

Giao diện quản lý đơn hàng.

Liên kết với:

```text
QuanLyDonHangActivity.java
```

### `activity_quan_ly_nguoi_dung.xml`

Giao diện quản lý người dùng.

Liên kết với:

```text
QuanLyNguoiDungActivity.java
```

### `activity_thong_ke.xml`

Giao diện thống kê.

Liên kết với:

```text
ThongKeActivity.java
```

## Layout item cho RecyclerView

Các file `item_...xml` dùng để hiển thị một dòng hoặc một thẻ trong danh sách.

Ví dụ:

```text
item_san_pham.xml
item_gio_hang.xml
item_don_hang.xml
item_nguoi_dung.xml
```

Nếu RecyclerView hiển thị 10 sản phẩm thì `item_san_pham.xml` sẽ được dùng 10 lần, mỗi lần gắn dữ liệu của một sản phẩm khác nhau.

## Drawable và màu

Màu chính nằm trong:

```text
app/src/main/res/values/colors.xml
```

Theme chính nằm trong:

```text
app/src/main/res/values/themes.xml
```

Các background bo góc, chip, header nằm trong:

```text
app/src/main/res/drawable
```


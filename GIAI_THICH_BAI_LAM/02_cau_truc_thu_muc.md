# 02. Cấu trúc thư mục

Code chính nằm trong:

```text
app/src/main
```

## Thư mục Java

```text
app/src/main/java/com/cuahangkinhmat
```

Gồm các package:

```text
activity
adapter
dao
database
model
```

## Ý nghĩa từng package

### `activity`

Chứa các màn hình của app. Mỗi Activity thường tương ứng với một layout XML.

Ví dụ:

```text
DangNhapActivity.java        -> activity_dang_nhap.xml
TrangChuActivity.java        -> activity_trang_chu.xml
QuanLySanPhamActivity.java   -> activity_quan_ly_san_pham.xml
```

Activity có nhiệm vụ:

- Ánh xạ view bằng `findViewById`.
- Gắn sự kiện bấm nút.
- Gọi DAO để lấy hoặc lưu dữ liệu.
- Chuyển màn hình bằng `Intent`.

### `model`

Chứa các lớp đối tượng dữ liệu.

Ví dụ:

```text
SanPham.java
NguoiDung.java
GioHang.java
DonHang.java
ChiTietDonHang.java
```

Các lớp này chủ yếu chứa thuộc tính, getter, setter. Chúng giúp code dễ hiểu hơn thay vì truyền nhiều biến rời rạc.

### `dao`

DAO là viết tắt của Data Access Object. Package này chứa các lớp chuyên làm việc với database.

Ví dụ:

```text
SanPhamDAO.java
NguoiDungDAO.java
GioHangDAO.java
DonHangDAO.java
```

Activity không thao tác SQL trực tiếp mà gọi DAO. DAO sẽ thêm, sửa, xóa, tìm kiếm dữ liệu trong SQLite.

### `database`

Chứa `DatabaseHelper.java`. Đây là lớp tạo database, tạo bảng và thêm dữ liệu mẫu.

### `adapter`

Chứa các adapter cho RecyclerView.

Ví dụ:

```text
SanPhamAdapter.java
GioHangAdapter.java
DonHangAdapter.java
```

Adapter nhận danh sách dữ liệu từ Activity, sau đó đổ dữ liệu đó lên từng item XML trong RecyclerView.

## Thư mục giao diện

```text
app/src/main/res/layout
```

Chứa các file XML giao diện màn hình và item danh sách.

## Thư mục màu, theme, drawable

```text
app/src/main/res/values
app/src/main/res/drawable
```

- `colors.xml`: khai báo màu dùng chung.
- `themes.xml`: khai báo theme chính.
- `drawable`: chứa background, icon, shape.


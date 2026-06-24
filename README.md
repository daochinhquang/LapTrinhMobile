# Ứng dụng quản lý cửa hàng kính mắt

Ứng dụng Android hỗ trợ người dùng xem và mua kính mắt, đồng thời cung cấp các chức năng quản trị sản phẩm, người dùng, đơn hàng và thống kê cho quản trị viên.

## 1. Giới thiệu đề tài

### 1.1. Bài toán

Các cửa hàng kính mắt cần quản lý nhiều loại sản phẩm, số lượng tồn kho, thông tin khách hàng và đơn hàng. Việc quản lý thủ công dễ gây nhầm lẫn, khó tìm kiếm và khó theo dõi tình trạng bán hàng.

Đề tài xây dựng một ứng dụng Android mô phỏng quy trình bán kính mắt, gồm hai nhóm người sử dụng:

- Khách hàng: đăng ký, đăng nhập, xem sản phẩm, tìm kiếm, xem chi tiết, thêm vào giỏ hàng và đặt hàng.
- Quản trị viên: quản lý sản phẩm, người dùng, đơn hàng và xem thống kê.

### 1.2. Mục tiêu

- Xây dựng ứng dụng Android bằng Java và XML.
- Lưu dữ liệu cục bộ bằng SQLite.
- Hỗ trợ đăng nhập và phân quyền admin/người dùng.
- Quản lý sản phẩm theo loại kính và thương hiệu.
- Thêm hình ảnh cho sản phẩm.
- Quản lý giỏ hàng và tạo đơn hàng.
- Theo dõi trạng thái đơn hàng.
- Cung cấp trang thống kê cơ bản.
- Tổ chức code theo các nhóm Activity, Model, DAO và Adapter.

## 2. Dataset

### 2.1. Nguồn dữ liệu

Dự án không sử dụng bộ dữ liệu tải từ Kaggle hoặc nguồn bên ngoài. Dữ liệu mẫu được tạo trực tiếp trong:

```text
app/src/main/java/com/cuahangkinhmat/database/DatabaseHelper.java
```

Khi ứng dụng chạy lần đầu, SQLite tạo database và thêm:

- Một tài khoản admin mặc định.
- Danh sách sản phẩm kính mắt mẫu.
- Các loại kính như gọng kính cận, tròng kính, kính râm và tròng đổi màu.

### 2.2. Link tải dữ liệu

Không có link tải riêng. Dữ liệu nằm trong source code của dự án và được tạo tự động khi ứng dụng khởi tạo database.

Database sau khi chạy có tên:

```text
CuaHangKinhMat.db
```

### 2.3. Mô tả các bảng và cột

#### Bảng `NguoiDung`

| Cột            | Kiểu dữ liệu | Ý nghĩa                    |
| -------------- | ------------ | -------------------------- |
| `maNguoiDung`  | INTEGER      | Mã người dùng, khóa chính  |
| `tenDangNhap`  | TEXT         | Tên đăng nhập, không trùng |
| `matKhau`      | TEXT         | Mật khẩu                   |
| `hoTen`        | TEXT         | Họ tên người dùng          |
| `email`        | TEXT         | Địa chỉ email              |
| `soDienThoai`  | TEXT         | Số điện thoại              |
| `diaChi`       | TEXT         | Địa chỉ                    |
| `loaiTaiKhoan` | TEXT         | `admin` hoặc `nguoidung`   |

#### Bảng `SanPham`

| Cột          | Kiểu dữ liệu | Ý nghĩa                 |
| ------------ | ------------ | ----------------------- |
| `maSanPham`  | INTEGER      | Mã sản phẩm, khóa chính |
| `tenSanPham` | TEXT         | Tên sản phẩm            |
| `moTa`       | TEXT         | Mô tả sản phẩm          |
| `gia`        | REAL         | Giá bán                 |
| `soLuongTon` | INTEGER      | Số lượng còn trong kho  |
| `thuongHieu` | TEXT         | Thương hiệu             |
| `loaiKinh`   | TEXT         | Loại kính               |
| `hinhAnh`    | TEXT         | Đường dẫn đến file ảnh  |

#### Bảng `GioHang`

| Cột           | Kiểu dữ liệu | Ý nghĩa               |
| ------------- | ------------ | --------------------- |
| `maGioHang`   | INTEGER      | Mã dòng giỏ hàng      |
| `maNguoiDung` | INTEGER      | Người sở hữu giỏ hàng |
| `maSanPham`   | INTEGER      | Sản phẩm trong giỏ    |
| `soLuong`     | INTEGER      | Số lượng muốn mua     |

#### Bảng `DonHang`

| Cột           | Kiểu dữ liệu | Ý nghĩa               |
| ------------- | ------------ | --------------------- |
| `maDonHang`   | INTEGER      | Mã đơn hàng           |
| `maNguoiDung` | INTEGER      | Người đặt hàng        |
| `ngayDat`     | TEXT         | Thời gian đặt hàng    |
| `tongTien`    | REAL         | Tổng giá trị đơn hàng |
| `trangThai`   | TEXT         | Trạng thái đơn hàng   |
| `diaChiGiao`  | TEXT         | Địa chỉ nhận hàng     |

#### Bảng `ChiTietDonHang`

| Cột         | Kiểu dữ liệu | Ý nghĩa                   |
| ----------- | ------------ | ------------------------- |
| `maChiTiet` | INTEGER      | Mã chi tiết               |
| `maDonHang` | INTEGER      | Mã đơn hàng               |
| `maSanPham` | INTEGER      | Mã sản phẩm               |
| `soLuong`   | INTEGER      | Số lượng sản phẩm         |
| `donGia`    | REAL         | Đơn giá tại thời điểm đặt |

## 3. Pipeline

Đây là ứng dụng quản lý dữ liệu, không phải dự án Machine Learning. Pipeline tương ứng của ứng dụng:

```text
Dữ liệu nhập
    ↓
Kiểm tra và tiền xử lý
    ↓
Model Java
    ↓
DAO
    ↓
SQLite
    ↓
Adapter
    ↓
Giao diện Activity/RecyclerView
```

### 3.1. Tiền xử lý

- Xóa khoảng trắng ở đầu và cuối dữ liệu nhập.
- Kiểm tra trường bắt buộc.
- Kiểm tra giá và số lượng phải hợp lệ.
- Kiểm tra tên đăng nhập không bị trùng.
- Kiểm tra số lượng mua không vượt quá tồn kho.
- Chuyển dữ liệu từ `Cursor` thành các đối tượng Model Java.

### 3.2. Train

Không áp dụng. Dự án không huấn luyện mô hình học máy và không có tập train.

### 3.3. Evaluate

Ứng dụng được đánh giá bằng kiểm thử chức năng:

- Đăng ký và đăng nhập.
- Phân quyền admin/người dùng.
- Thêm, sửa, xóa sản phẩm.
- Tìm kiếm và lọc sản phẩm.
- Chọn và hiển thị hình ảnh sản phẩm.
- Thêm vào giỏ hàng.
- Tạo và cập nhật đơn hàng.
- Xem dữ liệu trong Database Inspector.
- Build APK bằng Gradle.

### 3.4. Inference

Không áp dụng theo nghĩa Machine Learning. Trong ứng dụng này, bước tương đương là đọc dữ liệu từ SQLite và hiển thị kết quả lên giao diện.

## 4. Mô hình sử dụng

### 4.1. Mô hình kiến trúc phần mềm

Dự án tổ chức code theo mô hình đơn giản:

- `Model`: biểu diễn đối tượng dữ liệu.
- `DAO`: thực hiện truy vấn SQLite.
- `Activity`: xử lý giao diện và sự kiện.
- `Adapter`: hiển thị danh sách bằng RecyclerView.
- `DatabaseHelper`: tạo và nâng cấp database.

### 4.2. LR, DT, RF và các mô hình học máy

Ứng dụng không sử dụng:

- Logistic Regression (LR).
- Decision Tree (DT).
- Random Forest (RF).
- Neural Network hoặc mô hình học máy khác.

Lý do: mục tiêu đề tài là xây dựng ứng dụng quản lý và bán kính mắt, không có bài toán dự đoán hoặc phân loại cần huấn luyện mô hình.

SQLite được chọn vì:

- Có sẵn trong Android.
- Không cần máy chủ.
- Phù hợp với ứng dụng sinh viên và dữ liệu cục bộ.
- Dễ thực hiện CRUD.
- Có thể xem dữ liệu bằng Database Inspector.

## 5. Kết quả

### 5.1. Kết quả chức năng

| Chức năng                                      | Kết quả   |
| ---------------------------------------------- | --------- |
| Đăng ký tài khoản                              | Hoạt động |
| Đăng nhập                                      | Hoạt động |
| Phân quyền admin/người dùng                    | Hoạt động |
| Hiển thị và tìm kiếm sản phẩm                  | Hoạt động |
| Quản lý sản phẩm                               | Hoạt động |
| Chọn ảnh sản phẩm                              | Hoạt động |
| Hiển thị ảnh ở trang chủ, chi tiết và giỏ hàng | Hoạt động |
| Giỏ hàng                                       | Hoạt động |
| Đặt hàng                                       | Hoạt động |
| Quản lý đơn hàng                               | Hoạt động |
| Quản lý người dùng                             | Hoạt động |
| Thống kê                                       | Hoạt động |
| SQLite Database Inspector                      | Hoạt động |

### 5.2. Kết quả build

Dự án đã build thành công bằng Gradle:

```text
BUILD SUCCESSFUL
```

APK debug được tạo tại:

```text
app/build/outputs/apk/debug/app-debug.apk
```

### 5.3. Chỉ số đánh giá

Các chỉ số MAE, RMSE, R², Confusion Matrix và AUC không áp dụng vì dự án không sử dụng mô hình Machine Learning.

## 6. Hướng dẫn chạy

### 6.1. Yêu cầu

- Windows 10/11.
- Android Studio.
- JDK 11 hoặc JDK đi kèm Android Studio.
- Android SDK 36.
- Điện thoại Android hoặc emulator.
- Android 6.0 trở lên (`minSdk 23`).

### 6.2. Mở dự án

Mở Android Studio và chọn thư mục:

```text
BaiTapLonMobile
```

Chờ Android Studio hoàn thành Gradle Sync.

### 6.3. Tài khoản admin mặc định

```text
Tên đăng nhập: admin
Mật khẩu: admin123
```

Tài khoản người dùng thường được tạo tại màn hình đăng ký.

## 7. Cài môi trường

### 7.1. Android Studio

Trong SDK Manager, cài:

- Android SDK Platform 36.
- Android SDK Build-Tools.
- Android SDK Platform-Tools.
- Android Emulator nếu sử dụng máy ảo.

### 7.2. Gradle

Dự án sử dụng Gradle Wrapper nên không cần cài Gradle riêng.

Kiểm tra môi trường:

```powershell
.\gradlew.bat tasks
```

Build dự án:

```powershell
.\gradlew.bat assembleDebug
```

### 7.3. Kết nối điện thoại

1. Bật chế độ nhà phát triển.
2. Bật gỡ lỗi USB.
3. Kết nối điện thoại với máy tính.
4. Chấp nhận quyền gỡ lỗi USB.
5. Chọn điện thoại trong danh sách thiết bị của Android Studio.

## 8. Chạy train

Không áp dụng vì dự án không có mô hình Machine Learning.

Lệnh gần tương đương trong dự án là build ứng dụng:

```powershell
.\gradlew.bat assembleDebug
```

## 9. Chạy demo/inference

### 9.1. Chạy bằng Android Studio

1. Chọn emulator hoặc điện thoại.
2. Chọn cấu hình `app`.
3. Nhấn nút Run.
4. Đăng nhập bằng tài khoản admin hoặc tài khoản đã đăng ký.

### 9.2. Cài APK

File APK:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Cài bằng ADB:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

### 9.3. Xem SQLite

Trong Android Studio:

```text
View > Tool Windows > App Inspection > Database Inspector
```

Chọn process:

```text
com.cuahangkinhmat
```

Mở:

```text
CuaHangKinhMat.db
```

## 10. Cấu trúc thư mục dự án

```text
BaiTapLonMobile/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/cuahangkinhmat/
│       │   ├── activity/       # Các màn hình
│       │   ├── adapter/        # Adapter RecyclerView
│       │   ├── dao/            # Truy cập SQLite
│       │   ├── database/       # DatabaseHelper
│       │   ├── model/          # Các lớp dữ liệu
│       │   └── util/           # Hàm hỗ trợ hiển thị ảnh
│       └── res/
│           ├── drawable/       # Background và icon
│           ├── layout/         # Giao diện XML
│           ├── menu/           # Menu điều hướng
│           ├── mipmap/         # Logo ứng dụng
│           └── values/         # Màu, chuỗi và theme
├── gradle/
├── GIAI_THICH_BAI_LAM/         # Tài liệu giải thích chi tiết
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## 11. Tác giả

| Thông tin    | Nội dung                                   |
| ------------ | ------------------------------------------ |
| Họ và tên    | `Đào Chính Quang, Đào Mạnh Quân`           |
| Mã sinh viên | `10123263, 10123269`                       |
| Lớp          | `12523W.2`                                 |
| Trường       | `Trường Đai học Sư phạm Kỹ thuật Hưng Yên` |
| Môn học      | `Lập trình Mobile`                         |

## 12. Ghi chú

- Dữ liệu SQLite được lưu cục bộ trên từng thiết bị.
- Khi gỡ ứng dụng, dữ liệu SQLite của ứng dụng cũng bị xóa.
- Ảnh sản phẩm được lưu trong bộ nhớ riêng của ứng dụng và đường dẫn được lưu trong bảng `SanPham`.
- Đây là dự án học tập, chưa áp dụng các yêu cầu bảo mật của hệ thống thương mại thực tế.

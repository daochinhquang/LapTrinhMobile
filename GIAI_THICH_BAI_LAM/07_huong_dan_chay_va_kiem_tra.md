# 07. Hướng dẫn chạy và kiểm tra

## Chạy app

1. Mở project bằng Android Studio.
2. Chọn emulator hoặc máy thật.
3. Bấm nút Run.
4. App sẽ mở màn hình đăng nhập.

## Tài khoản admin mặc định

```text
Tên đăng nhập: admin
Mật khẩu: admin123
```

Tài khoản này được tạo trong `DatabaseHelper.java` khi app tạo database lần đầu.

## Xem SQLite trong Android Studio

1. Chạy app trên emulator.
2. Vào:

```text
View > Tool Windows > App Inspection
```

3. Chọn tab:

```text
Database Inspector
```

4. Chọn process:

```text
com.cuahangkinhmat
```

5. Mở database:

```text
CuaHangKinhMat.db
```

6. Xem các bảng:

```text
NguoiDung
SanPham
DonHang
ChiTietDonHang
GioHang
```

## Nếu không thấy database

Hãy chạy app và đăng nhập trước. Database chỉ được tạo khi code gọi `DatabaseHelper`.

Nếu đã từng chạy bản cũ và muốn tạo lại database sạch:

1. Gỡ app khỏi emulator.
2. Chạy lại app.
3. SQLite sẽ tạo lại database từ đầu.

## Build bằng terminal

Trong thư mục project, chạy:

```text
.\gradlew.bat assembleDebug
```

Nếu build thành công sẽ có APK ở:

```text
app/build/outputs/apk/debug/app-debug.apk
```


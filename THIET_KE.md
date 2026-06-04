# PHẦN 1 - THIẾT KẾ KIẾN TRÚC

## 1. Luồng đăng nhập cấp Token

User -> AuthController -> AuthService

1. Người dùng gửi username/password.
2. Hệ thống xác thực tài khoản.
3. Sinh Access Token (15 phút).
4. Sinh Refresh Token (7 ngày).
5. Lưu Refresh Token vào database.
6. Trả về Access Token và Refresh Token.

---

## 2. Luồng làm mới Access Token

User -> AuthController -> AuthService

1. Client gửi Refresh Token.
2. Kiểm tra Refresh Token tồn tại.
3. Kiểm tra Refresh Token chưa hết hạn.
4. Kiểm tra Refresh Token chưa bị Revoke.
5. Sinh Access Token mới.
6. Trả về Access Token mới.

---

## 3. Luồng Revoke Token

Admin/User -> AuthController -> AuthService

1. Gửi yêu cầu Revoke.
2. Tìm Refresh Token trong database.
3. Đánh dấu revoked = true.
4. Từ thời điểm đó Refresh Token không thể sử dụng.
5. Người dùng phải đăng nhập lại.

---

## Chiến lược lưu trạng thái Revoke

Lưu trạng thái revoked trong bảng RefreshToken.

Mỗi lần Refresh Token được sử dụng:

* Kiểm tra token tồn tại.
* Kiểm tra chưa hết hạn.
* Kiểm tra revoked = false.

Ưu điểm:

* Kiểm tra nhanh.
* Dễ quản lý.
* Phù hợp hệ thống Spring Security với JWT.

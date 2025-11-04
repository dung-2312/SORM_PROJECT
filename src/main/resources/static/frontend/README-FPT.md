# Ứng dụng Quản lý Nhà công vụ FPT

## Tổng quan
Ứng dụng quản lý nhà công vụ FPT được thiết kế đặc biệt cho việc quản lý và sử dụng nhà công vụ của tập đoàn FPT. Hệ thống hỗ trợ đăng nhập với nhiều vai trò khác nhau và cung cấp giao diện thân thiện cho người dùng.

## Tính năng chính

### 🔐 Hệ thống đăng nhập
- **Đăng nhập đa vai trò**: User, Staff, Admin
- **Xác thực JWT**: Bảo mật cao với token
- **Demo mode**: Hỗ trợ đăng nhập demo để test
- **Responsive design**: Tương thích mọi thiết bị

### 👤 Dashboard cho User
- **Thông tin cá nhân**: Hiển thị thông tin phòng và thời gian ở
- **Thống kê nhanh**: Số ngày ở, hóa đơn chưa thanh toán, yêu cầu dịch vụ
- **Thao tác nhanh**: Xem hóa đơn, yêu cầu dịch vụ, liên hệ hỗ trợ
- **Biểu đồ sử dụng**: Theo dõi lịch sử sử dụng phòng

## Cách sử dụng

### 1. Truy cập trang đăng nhập
Mở file `fpt-login.html` trong trình duyệt web.

### 2. Đăng nhập với tài khoản demo
Sử dụng một trong các tài khoản demo sau:

| Tài khoản | Mật khẩu | Vai trò | Trang chuyển hướng |
|-----------|----------|---------|-------------------|
| `user` | `user123` | User | `user-dashboard.html` |
| `staff` | `staff123` | Staff | `index.html` |
| `admin` | `admin123` | Admin | `index.html` |
| `fpt.user` | `fpt123` | FPT User | `user-dashboard.html` |

### 3. Khám phá dashboard
Sau khi đăng nhập thành công với vai trò User, bạn sẽ được chuyển đến trang dashboard với các tính năng:

- **Thông tin phòng**: Hiển thị số phòng hiện tại
- **Thống kê**: Số ngày đã ở, hóa đơn chưa thanh toán
- **Thao tác nhanh**: Các chức năng thường dùng
- **Hoạt động gần đây**: Lịch sử các hoạt động
- **Biểu đồ**: Theo dõi lịch sử sử dụng

## Cấu trúc file

```
frontend/
├── fpt-login.html          # Trang đăng nhập FPT
├── user-dashboard.html     # Dashboard cho User
├── js/
│   └── fpt-auth.js         # Module xác thực FPT
├── css/
│   └── style.css           # CSS chính (đã cập nhật theme FPT)
└── README-FPT.md          # Tài liệu này
```

## Tính năng kỹ thuật

### 🎨 Theme FPT
- **Màu sắc chính**: 
  - Primary: #0066CC (Xanh FPT)
  - Secondary: #00A651 (Xanh lá)
  - Accent: #FF6B35 (Cam)
- **Font chữ**: Inter (hiện đại, dễ đọc)
- **Responsive**: Tương thích mobile và desktop

### 🔧 Module xác thực
- **FPTAuth.login()**: Đăng nhập
- **FPTAuth.logout()**: Đăng xuất
- **FPTAuth.checkAuth()**: Kiểm tra trạng thái
- **FPTAuth.redirectByRole()**: Chuyển hướng theo vai trò

### 📱 Responsive Design
- **Mobile**: Tối ưu cho màn hình nhỏ
- **Tablet**: Layout linh hoạt
- **Desktop**: Giao diện đầy đủ

## Hướng dẫn phát triển

### Thêm tính năng mới
1. Tạo file HTML mới trong thư mục `frontend/`
2. Import module `fpt-auth.js`
3. Sử dụng `FPTAuth.checkAuth()` để kiểm tra đăng nhập
4. Áp dụng theme FPT với các biến CSS đã định nghĩa

### Tích hợp API thật
1. Cập nhật `FPT_API_CONFIG.baseURL` trong `fpt-auth.js`
2. Đảm bảo API trả về đúng format JWT
3. Test với các endpoint thật

### Customize theme
Chỉnh sửa các biến CSS trong `:root`:
```css
:root {
    --fpt-primary: #0066CC;
    --fpt-secondary: #00A651;
    --fpt-accent: #FF6B35;
    /* ... */
}
```

## Troubleshooting

### Lỗi đăng nhập
- Kiểm tra console để xem lỗi chi tiết
- Đảm bảo API endpoint hoạt động
- Sử dụng demo login nếu API chưa sẵn sàng

### Lỗi chuyển hướng
- Kiểm tra file `fpt-auth.js` có được load không
- Đảm bảo các file HTML tồn tại
- Kiểm tra quyền truy cập file

### Lỗi hiển thị
- Kiểm tra đường dẫn CSS và JS
- Đảm bảo Bootstrap và Chart.js được load
- Kiểm tra console để xem lỗi JavaScript

## Liên hệ hỗ trợ
- **Email**: support@fpt.com.vn
- **Hotline**: 1900-xxxx
- **Documentation**: [Link tài liệu]

---
*Phát triển bởi FPT Software - 2024*


# FPT Residence - Ứng dụng đặt phòng online

## 🎯 Tổng quan
Ứng dụng đặt phòng online cho nhà công vụ FPT, được thiết kế như một ứng dụng khách sạn hiện đại (tương tự Agoda) nhưng dành riêng cho nhân viên FPT.

## 🚀 Tính năng chính

### 1. **Đăng nhập thông minh**
- Đăng nhập với tài khoản FPT
- Hỗ trợ demo login để test
- Tự động chuyển hướng theo vai trò

### 2. **Tìm kiếm phòng**
- Chọn ngày nhận/trả phòng
- Lọc theo số người
- Hiển thị phòng còn trống
- Giá phòng theo ngày

### 3. **Chọn phòng**
- Xem danh sách phòng khả dụng
- Thông tin chi tiết từng phòng
- Tiện ích và giá cả
- Trạng thái phòng (trống/đã thuê/bảo trì)

### 4. **Thông tin cá nhân**
- Form nhập thông tin đầy đủ
- Validation dữ liệu
- Lưu thông tin tự động

### 5. **Xác nhận đặt phòng**
- Tóm tắt đặt phòng
- Thông tin liên hệ
- Điều khoản và điều kiện
- Xác nhận cuối cùng

## 📱 Cách sử dụng

### Bước 1: Đăng nhập
1. Mở `fpt-login.html`
2. Đăng nhập với:
   - **User**: `user/user123`
   - **Admin**: `admin/admin123`
   - **Staff**: `staff/staff123`

### Bước 2: Tìm kiếm phòng
1. Chọn ngày nhận phòng
2. Chọn ngày trả phòng
3. Chọn số người
4. Nhấn "Tìm phòng"

### Bước 3: Chọn phòng
1. Xem danh sách phòng khả dụng
2. Click "Chọn phòng" cho phòng mong muốn
3. Nhấn "Xác nhận chọn phòng"

### Bước 4: Nhập thông tin
1. Điền đầy đủ thông tin cá nhân
2. Kiểm tra lại thông tin
3. Nhấn "Tiếp tục"

### Bước 5: Xác nhận
1. Xem lại tóm tắt đặt phòng
2. Kiểm tra thông tin liên hệ
3. Đồng ý điều khoản
4. Nhấn "Xác nhận đặt phòng"

## 🎨 Giao diện

### **Header**
- Logo FPT và tiêu đề
- Thông tin user
- Nút đăng xuất

### **Step Indicator**
- 4 bước rõ ràng
- Hiển thị tiến độ
- Màu sắc trực quan

### **Search Widget**
- Form tìm kiếm đơn giản
- Validation ngày tháng
- Giao diện thân thiện

### **Room Cards**
- Hình ảnh phòng
- Thông tin chi tiết
- Giá cả rõ ràng
- Trạng thái phòng
- Nút chọn phòng

### **Booking Summary**
- Tóm tắt đầy đủ
- Tính toán tự động
- Thông tin rõ ràng

## 🔧 Cấu trúc kỹ thuật

### **Single Page Application (SPA)**
- Tất cả trong một file HTML
- JavaScript quản lý state
- Không cần reload trang

### **State Management**
```javascript
let currentStep = 1;           // Bước hiện tại
let selectedRoom = null;       // Phòng đã chọn
let searchResults = [];        // Kết quả tìm kiếm
let bookingData = {};          // Dữ liệu đặt phòng
```

### **Step Flow**
1. **Search** → Tìm kiếm phòng
2. **Rooms** → Chọn phòng
3. **Info** → Nhập thông tin
4. **Confirm** → Xác nhận

### **Mock Data**
- Dữ liệu phòng mẫu
- Giá cả thực tế
- Trạng thái phòng
- Tiện ích phòng

## 📊 Dữ liệu mẫu

### **Loại phòng**
- **Standard**: 500,000 VND/ngày
- **Deluxe**: 800,000 VND/ngày  
- **Family**: 1,200,000 VND/ngày
- **VIP**: 2,000,000 VND/ngày

### **Tiện ích**
- WiFi, Điều hòa, TV
- Tủ lạnh, Máy giặt
- Bếp, Ban công (VIP)

### **Trạng thái**
- **Available**: Còn trống
- **Occupied**: Đã thuê
- **Maintenance**: Bảo trì

## 🎯 Lợi ích

### **Cho User**
- Đặt phòng online 24/7
- Không cần gặp lễ tân
- Thông tin rõ ràng
- Giao diện thân thiện

### **Cho Quản lý**
- Giảm tải công việc
- Tự động hóa quy trình
- Theo dõi đặt phòng
- Báo cáo chi tiết

## 🔮 Tính năng tương lai

### **Phase 2**
- Tích hợp thanh toán online
- Gửi email xác nhận
- Lịch sử đặt phòng
- Đánh giá phòng

### **Phase 3**
- Ứng dụng mobile
- Push notification
- Chat hỗ trợ
- QR code check-in

## 🛠️ Troubleshooting

### **Lỗi thường gặp**
1. **Không tìm thấy phòng**: Kiểm tra ngày tháng
2. **Không chọn được phòng**: Phòng có thể đã được đặt
3. **Lỗi validation**: Kiểm tra thông tin bắt buộc

### **Debug**
- Mở Developer Tools (F12)
- Xem Console logs
- Kiểm tra localStorage
- Test với dữ liệu mẫu

## 📞 Hỗ trợ

- **Email**: support@fpt.com.vn
- **Hotline**: 1900-xxxx
- **Documentation**: [Link tài liệu]

---
*Phát triển bởi FPT Software - 2024*


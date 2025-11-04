# Hướng dẫn Debug - Lỗi đăng nhập FPT

## Vấn đề
Khi đăng nhập với `user/user123`, hệ thống báo "đang chuyển hướng" nhưng sau đó vẫn ở lại trang đăng nhập.

## Nguyên nhân
Vòng lặp vô hạn trong logic chuyển hướng:
1. Đăng nhập thành công → chuyển đến `user-dashboard.html`
2. `user-dashboard.html` load → gọi `initAuth()`
3. `initAuth()` kiểm tra auth → chuyển về `fpt-login.html`
4. Lặp lại từ bước 1

## Giải pháp đã áp dụng

### 1. Tắt auto-init cho user-dashboard
```javascript
// Trong user-dashboard.html
window.FPT_AUTO_INIT_DISABLED = true;
```

### 2. Cải thiện logic initAuth()
- Kiểm tra trang hiện tại trước khi chuyển hướng
- Tránh vòng lặp redirect

### 3. Thêm debug logs
- Console.log để theo dõi quá trình
- Kiểm tra auth status

## Cách test

### Bước 1: Mở trang test
Mở `test-login.html` để kiểm tra:
- Auth status hiện tại
- Demo login
- Redirect logic

### Bước 2: Test đăng nhập
1. Mở `fpt-login.html`
2. Mở Developer Tools (F12)
3. Đăng nhập với `user/user123`
4. Xem console logs

### Bước 3: Kiểm tra localStorage
```javascript
// Trong console
localStorage.getItem('jwt_token')
localStorage.getItem('username')
localStorage.getItem('user_role')
```

## Debug Commands

### Kiểm tra auth status
```javascript
FPTAuth.checkAuth()
```

### Test demo login
```javascript
FPTAuth.demoLogin('user', 'user123')
```

### Clear data
```javascript
FPTAuth.logout()
```

### Manual redirect
```javascript
FPTAuth.redirectByRole('user')
```

## Expected Flow

1. **Login Page** (`fpt-login.html`)
   - User nhập `user/user123`
   - Demo login thành công
   - Lưu token vào localStorage
   - Redirect đến `user-dashboard.html`

2. **User Dashboard** (`user-dashboard.html`)
   - Load page
   - Check auth status
   - Nếu authenticated + role = user → stay
   - Nếu not authenticated → redirect to login
   - Nếu wrong role → redirect to appropriate page

## Troubleshooting

### Nếu vẫn bị loop:
1. Clear browser cache
2. Clear localStorage: `localStorage.clear()`
3. Refresh page
4. Test lại

### Nếu không redirect:
1. Kiểm tra console errors
2. Kiểm tra file paths
3. Test với `test-login.html`

### Nếu sai role:
1. Kiểm tra `user_role` trong localStorage
2. Test với các tài khoản khác:
   - `admin/admin123`
   - `staff/staff123`

## Files liên quan

- `fpt-login.html` - Trang đăng nhập
- `user-dashboard.html` - Dashboard cho user
- `js/fpt-auth.js` - Module xác thực
- `test-login.html` - Trang test debug

## Contact
Nếu vẫn gặp vấn đề, hãy:
1. Mở Developer Tools
2. Chụp screenshot console logs
3. Gửi thông tin để debug tiếp


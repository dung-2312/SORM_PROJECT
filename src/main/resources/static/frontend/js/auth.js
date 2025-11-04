/**
 * Hàm này chạy ngay khi file script được tải.
 * Nhiệm vụ chính là kiểm tra người dùng có được phép ở lại trang hiện tại không.
 */
function handleInitialAuth() {
    const token = localStorage.getItem('jwt_token');
    const isLoginPage = window.location.pathname.endsWith('fpt-login.html');

    // Nếu không phải trang login và không có token -> Đuổi về trang login
    if (!isLoginPage && !token) {
        window.location.replace('fpt-login.html');
        return;
    }

    // Nếu đang ở trang login nhưng đã có token -> Đưa vào trang chính
    if (isLoginPage && token) {
        window.location.replace('index.html');
        return;
    }
}

// Gọi hàm kiểm tra ngay lập tức
handleInitialAuth();


/**
 * Hàm này sẽ được gọi khi cây DOM đã được tải xong.
 * Nhiệm vụ chính là gắn các sự kiện (event listener) vào các phần tử trên trang.
 */
document.addEventListener('DOMContentLoaded', () => {
    // Gắn sự kiện cho form đăng nhập (chỉ có trên trang login.html)
    const loginForm = document.getElementById('login-form');
    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }

    // Gắn sự kiện cho nút đăng xuất (chỉ có trên trang index.html)
    const logoutButton = document.getElementById('logout-button');
    if (logoutButton) {
        logoutButton.addEventListener('click', handleLogout);
    }

    // Hiển thị thông tin người dùng trên sidebar (chỉ có trên trang index.html)
    displayUserInfo();
});


/**
 * Xử lý sự kiện submit của form đăng nhập
 */
async function handleLogin(event) {
    event.preventDefault();

    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const errorMessageDiv = document.getElementById('error-message');
    
    errorMessageDiv.classList.add('d-none'); // Ẩn lỗi cũ

    try {
        // Sử dụng biến API_BASE_URL đã được khai báo trong config.js
        const response = await fetch(`${API_BASE_URL}/authenticate`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || 'Đăng nhập thất bại!');
        }

        const data = await response.json();
        
        // Lưu token và chuyển hướng
        localStorage.setItem('jwt_token', data.jwt);
        window.location.href = 'index.html';

    } catch (error) {
        errorMessageDiv.textContent = error.message;
        errorMessageDiv.classList.remove('d-none'); // Hiển thị lỗi mới
    }
}

/**
 * Xử lý sự kiện click nút đăng xuất
 */
function handleLogout(event) {
    if (event) event.preventDefault();
    localStorage.removeItem('jwt_token');
    window.location.href = 'fpt-login.html';
}

/**
 * Hiển thị thông tin người dùng (ví dụ: username) trên giao diện
 */
function displayUserInfo() {
    const usernameDisplay = document.getElementById('username-display');
    const token = localStorage.getItem('jwt_token');

    if (usernameDisplay && token) {
        try {
            const decodedToken = parseJwt(token);
            if(decodedToken && decodedToken.sub) {
                usernameDisplay.textContent = decodedToken.sub;
            } else {
                throw new Error("Invalid token payload");
            }
        } catch (e) {
            console.error("Failed to decode token, logging out:", e);
            handleLogout(); // Nếu token không hợp lệ, tự động đăng xuất
        }
    }
}

/**
 * Hàm phụ để giải mã payload của JWT
 */
function parseJwt(token) {
    try {
        const base64Url = token.split('.')[1];
        const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
        const jsonPayload = decodeURIComponent(atob(base64).split('').map(function(c) {
            return '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2);
        }).join(''));

        return JSON.parse(jsonPayload);
    } catch (e) {
        return null;
    }
}
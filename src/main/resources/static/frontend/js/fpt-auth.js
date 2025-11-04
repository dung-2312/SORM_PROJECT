/**
 * ======================================================
 *  🌐 FPT Authentication Module
 *  Version: Unified Login + Booking Flow (v3.0)
 *  Author: Dung + ChatGPT
 * ======================================================
 *  ✅ Một file login duy nhất: fpt-login.html
 *  ✅ Admin → index.html
 *  ✅ User → fpt-booking-app.html
 *  ✅ Flow: Room Booking + Service Booking + Confirm
 * ======================================================
 */

// ==========================
// 🔧 API CONFIGURATION
// ==========================
const FPT_API_CONFIG = {
    baseURL: 'http://localhost:8080/api',
    endpoints: {
        authenticate: '/authenticate',
        userProfile: '/user/profile',
        logout: '/logout'
    }
};

// ==========================
// 👥 USER ROLES
// ==========================
const USER_ROLES = {
    ADMIN: 'admin',
    USER: 'user',
    STAFF: 'staff'
};

// ==========================
// 📦 TOKEN STORAGE UTILITIES
// ==========================
const TokenStorage = {
    save(token, role, username) {
        localStorage.setItem('jwt_token', token);
        localStorage.setItem('user_role', role);
        localStorage.setItem('username', username);
        localStorage.setItem('login_time', new Date().toISOString());
    },
    clear() {
        localStorage.removeItem('jwt_token');
        localStorage.removeItem('user_role');
        localStorage.removeItem('username');
        localStorage.removeItem('login_time');
    },
    getToken() {
        return localStorage.getItem('jwt_token');
    },
    getRole() {
        return localStorage.getItem('user_role');
    },
    getUsername() {
        return localStorage.getItem('username');
    }
};

// ==========================
// ⚙️ API CLIENT
// ==========================
class APIClient {
    static async post(url, body) {
        const response = await fetch(`${FPT_API_CONFIG.baseURL}${url}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        return response;
    }

    static async get(url) {
        const token = TokenStorage.getToken();
        const response = await fetch(`${FPT_API_CONFIG.baseURL}${url}`, {
            headers: {
                'Authorization': `Bearer ${token}`,
                'Content-Type': 'application/json'
            }
        });
        return response;
    }
}

// ==========================
// 🔐 AUTH SERVICE
// ==========================
class AuthService {
    static async login(username, password) {
        try {
            const response = await APIClient.post(FPT_API_CONFIG.endpoints.authenticate, {
                username,
                password,
                system: 'fpt_residence'
            });

            if (!response.ok) {
                console.warn('⚠️ Backend login failed — switching to demo mode');
                return AuthService.demoLogin(username, password);
            }

            const data = await response.json();
            if (!data.jwt) throw new Error('Phản hồi không hợp lệ từ server');

            TokenStorage.save(data.jwt, data.role || USER_ROLES.USER, username);
            return { success: true, token: data.jwt, role: data.role, username };
        } catch (err) {
            console.error('Login error:', err);
            return AuthService.demoLogin(username, password);
        }
    }

    static async logout() {
        const token = TokenStorage.getToken();
        try {
            if (token) {
                await fetch(`${FPT_API_CONFIG.baseURL}${FPT_API_CONFIG.endpoints.logout}`, {
                    method: 'POST',
                    headers: {
                        'Authorization': `Bearer ${token}`,
                        'Content-Type': 'application/json'
                    }
                });
            }
        } catch (err) {
            console.warn('Logout API error, ignoring...', err);
        } finally {
            TokenStorage.clear();
            console.log('✅ Logged out successfully');
            window.location.href = './fpt-login.html';
        }
    }

    static async getProfile() {
        const token = TokenStorage.getToken();
        if (!token) throw new Error('Chưa đăng nhập');
        const res = await APIClient.get(FPT_API_CONFIG.endpoints.userProfile);
        if (!res.ok) throw new Error('Không thể lấy thông tin người dùng');
        return res.json();
    }

    static isAuthenticated() {
        const token = TokenStorage.getToken();
        if (!token) return false;
        const decoded = AuthService.parseJwt(token);
        if (!decoded || decoded.exp < Date.now() / 1000) {
            TokenStorage.clear();
            return false;
        }
        return true;
    }

    static getRole() {
        return TokenStorage.getRole();
    }

    static parseJwt(token) {
        try {
            const base64Url = token.split('.')[1];
            const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
            return JSON.parse(atob(base64));
        } catch {
            return null;
        }
    }

    // 🧪 DEMO LOGIN (Offline)
    static demoLogin(username, password) {
        const demoUsers = {
            admin: { password: 'admin123', role: USER_ROLES.ADMIN },
            user: { password: 'user123', role: USER_ROLES.USER },
            staff: { password: 'staff123', role: USER_ROLES.STAFF }
        };

        const user = demoUsers[username];
        if (!user || user.password !== password)
            return { success: false, error: 'Tên đăng nhập hoặc mật khẩu không đúng!' };

        const header = btoa(JSON.stringify({ alg: 'HS256', typ: 'JWT' }));
        const payload = btoa(JSON.stringify({
            sub: username,
            role: user.role,
            exp: Math.floor(Date.now() / 1000) + 86400
        }));
        const token = `${header}.${payload}.demo`;

        TokenStorage.save(token, user.role, username);
        return { success: true, token, role: user.role, username };
    }

    static redirectByRole(role) {
        if (role === USER_ROLES.ADMIN || role === USER_ROLES.STAFF) {
            window.location.href = 'index.html';
        } else if (role === USER_ROLES.USER) {
            window.location.href = 'fpt-booking-app.html';
        } else {
            window.location.href = './fpt-login.html';
        }
    }

    static init() {
        const path = window.location.pathname;
        const isLoginPage = path.includes('fpt-login.html');

        if (AuthService.isAuthenticated()) {
            const role = AuthService.getRole();
            if (isLoginPage) {
                AuthService.redirectByRole(role);
            }
        } else {
            if (!isLoginPage) {
                window.location.href = './fpt-login.html';
            }
        }
    }
}

// ==========================
// 🌍 GLOBAL EXPORT
// ==========================
window.FPTAuth = {
    login: AuthService.login,
    logout: AuthService.logout,
    getProfile: AuthService.getProfile,
    isAuthenticated: AuthService.isAuthenticated,
    redirectByRole: AuthService.redirectByRole,
    init: AuthService.init,
    demoLogin: AuthService.demoLogin
};

// ==========================
// 🚀 INITIALIZATION + BOOKING FLOW
// ==========================
document.addEventListener('DOMContentLoaded', () => {
    // 🔄 Check đăng nhập
    if (!window.location.pathname.includes('fpt-login.html')) {
        console.log('🔄 Initializing FPTAuth...');
        setTimeout(() => AuthService.init(), 100);
    }

    // ===================
    // 🚪 Logout button
    // ===================
    const logoutBtn = document.getElementById('logout-btn');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', async () => {
            await FPTAuth.logout();
        });
    }

    // ===================
    // 🏨 Room & Service Flow
    // ===================
    const roomBtn = document.getElementById('room-booking-card');
    const serviceBtn = document.getElementById('services-card');
    const searchBtn = document.querySelector('.btn-search');
    const backBtn = document.getElementById('back-btn');
    const confirmBtn = document.getElementById('confirm-room-btn');

    const sections = {
        landing: document.getElementById('landing-section'),
        search: document.getElementById('section-search'),
        rooms: document.getElementById('section-rooms'),
        confirm: document.getElementById('section-confirm'),
        services: document.getElementById('section-services'),
        food: document.getElementById('section-food'),
        laundry: document.getElementById('section-laundry')
    };

    const stepIndicator = document.getElementById('step-indicator');

    function hideAll() {
        Object.values(sections).forEach(sec => sec && (sec.style.display = 'none'));
    }

    function showSection(name) {
        hideAll();
        const sec = sections[name];
        if (sec) sec.style.display = 'block';
        console.log(`👉 Showing section: ${name}`);
    }

    function showStepIndicator(show) {
        if (stepIndicator) stepIndicator.style.display = show ? 'flex' : 'none';
    }

    // === 1️⃣ ROOM BOOKING FLOW ===
    if (roomBtn) {
        roomBtn.addEventListener('click', () => {
            if (!AuthService.isAuthenticated()) {
                window.location.href = './fpt-login.html';
                return;
            }
            showStepIndicator(true);
            showSection('search');
        });
    }

    if (searchBtn) {
        searchBtn.addEventListener('click', e => {
            e.preventDefault();
            showStepIndicator(true);
            showSection('rooms');
        });
    }

    if (confirmBtn) {
        confirmBtn.addEventListener('click', () => {
            showSection('confirm');
        });
    }

    if (backBtn) {
        backBtn.addEventListener('click', () => {
            showSection('search');
        });
    }

    // === 2️⃣ SERVICE FLOW ===
    if (serviceBtn) {
        serviceBtn.addEventListener('click', () => {
            if (!AuthService.isAuthenticated()) {
                window.location.href = './fpt-login.html';
                return;
            }
            showStepIndicator(false);
            showSection('services');
        });
    }

    const foodCard = document.getElementById('food-service-card');
    const laundryCard = document.getElementById('laundry-service-card');
    const backToService = document.getElementById('back-to-info-btn');
    const confirmService = document.getElementById('confirm-order-btn');

    if (foodCard) foodCard.addEventListener('click', () => showSection('food'));
    if (laundryCard) laundryCard.addEventListener('click', () => showSection('laundry'));
    if (backToService) backToService.addEventListener('click', () => showSection('services'));
    if (confirmService) confirmService.addEventListener('click', () => showSection('confirm'));

    // === Ẩn hết lúc đầu, chỉ hiện landing ===
    hideAll();
    if (sections.landing) sections.landing.style.display = 'block';
});

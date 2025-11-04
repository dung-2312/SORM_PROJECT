package com.residence.management.api;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    
    public static void main(String[] args) {
        // 1. Tạo một đối tượng mã hóa BCrypt
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 2. Định nghĩa mật khẩu gốc bạn muốn mã hóa
        String rawPassword = "123"; 
        
        // 3. Thực hiện mã hóa
        String encodedPassword = encoder.encode(rawPassword);
        
        // 4. In kết quả ra màn hình console
        System.out.println("====================================================================");
        System.out.println("Mật khẩu gốc: " + rawPassword);
        System.out.println("Mật khẩu đã mã hóa (BCrypt): " + encodedPassword);
    }
}
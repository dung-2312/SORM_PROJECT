package com.residence.management.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.UserAccount;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Integer> {

    // Phương thức quan trọng cho việc đăng nhập
    Optional<UserAccount> findByUsername(String username);
}
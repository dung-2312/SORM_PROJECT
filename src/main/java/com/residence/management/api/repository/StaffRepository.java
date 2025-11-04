package com.residence.management.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Staff;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Integer> {

    // Tìm kiếm nhân viên theo email
    Optional<Staff> findByEmail(String email);
}
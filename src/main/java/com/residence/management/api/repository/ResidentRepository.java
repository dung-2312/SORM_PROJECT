package com.residence.management.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Resident;

@Repository
public interface ResidentRepository extends JpaRepository<Resident, Integer> {
    
    // Tìm kiếm một cư dân dựa trên số CMND/CCCD
    Optional<Resident> findByIdNumber(String idNumber);

    // Tìm kiếm cư dân theo email
    Optional<Resident> findByEmail(String email);

    // Tìm kiếm cư dân theo email (trả về list)
    @Query("SELECT r FROM Resident r WHERE r.email = :email")
    List<Resident> findByEmailList(@Param("email") String email);

    // Tìm kiếm cư dân theo tên
    @Query("SELECT r FROM Resident r WHERE r.fullName LIKE %:name%")
    List<Resident> findByFullNameContaining(@Param("name") String name);
}
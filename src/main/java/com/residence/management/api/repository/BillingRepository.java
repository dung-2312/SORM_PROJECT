package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Billing;
import com.residence.management.api.entity.Resident;

@Repository
public interface BillingRepository extends JpaRepository<Billing, Integer> {

    // Tìm tất cả các hóa đơn của một cư dân cụ thể
    List<Billing> findByResident(Resident resident);

    // Tìm tất cả các hóa đơn theo trạng thái (ví dụ: 'Unpaid')
    List<Billing> findByStatus(String status);
}
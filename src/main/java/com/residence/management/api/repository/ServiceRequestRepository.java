package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Resident;
import com.residence.management.api.entity.ServiceRequest;

@Repository
public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Integer> {

    // Tìm tất cả các yêu cầu của một cư dân cụ thể
    List<ServiceRequest> findByResident(Resident resident);

    // Tìm tất cả các yêu cầu theo trạng thái
    List<ServiceRequest> findByStatus(String status);
}
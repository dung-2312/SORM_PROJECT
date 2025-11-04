package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Report;

@Repository
public interface ReportRepository extends JpaRepository<Report, Integer> {

    // Tìm các báo cáo theo loại
    List<Report> findByReportType(String reportType);
}
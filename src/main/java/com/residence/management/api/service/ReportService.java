package com.residence.management.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.residence.management.api.entity.Report;
import com.residence.management.api.repository.ReportRepository;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public Optional<Report> getReportById(Integer id) {
        return reportRepository.findById(id);
    }

    public Report saveReport(Report report) {
        // Logic phức tạp để tạo báo cáo (ví dụ: đếm số phòng trống, tính tổng doanh thu)
        // sẽ được viết ở đây. Hiện tại chỉ là lưu cơ bản.
        return reportRepository.save(report);
    }

    public void deleteReportById(Integer id) {
        reportRepository.deleteById(id);
    }
}
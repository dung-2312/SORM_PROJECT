package com.residence.management.api.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "reports") // KHỚP VỚI CSDL
@Getter
@Setter
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id") // KHỚP VỚI CSDL
    private Integer id;

    @Column(name = "report_type", length = 50) // KHỚP VỚI CSDL
    private String reportType;

    @CreationTimestamp
    @Column(name = "generated_date", updatable = false) // KHỚP VỚI CSDL
    private LocalDateTime generatedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "generated_by") // KHỚP VỚI CSDL
    private UserAccount generatedBy;

    @Column(name = "file_path", length = 255) // KHỚP VỚI CSDL
    private String filePath;
}
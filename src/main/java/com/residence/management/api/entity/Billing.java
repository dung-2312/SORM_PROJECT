package com.residence.management.api.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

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
@Table(name = "billings") // KHỚP VỚI CSDL
@Getter
@Setter
public class Billing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bill_id") // KHỚP VỚI CSDL
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resident_id", nullable = false) // KHỚP VỚI CSDL
    private Resident resident;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false) // KHỚP VỚI CSDL
    private Room room;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "bill_date") // KHỚP VỚI CSDL
    private LocalDate billDate;

    @Column(name = "due_date") // KHỚP VỚI CSDL
    private LocalDate dueDate;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "payment_method", length = 50) // KHỚP VỚI CSDL
    private String paymentMethod;
}
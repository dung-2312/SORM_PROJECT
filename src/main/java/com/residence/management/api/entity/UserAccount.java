package com.residence.management.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_accounts") // KHỚP VỚI CSDL
@Getter
@Setter
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id") // KHỚP VỚI CSDL
    private Integer id;

    @Column(name = "username")
    private String username;

    @Column(name = "password_hash") // KHỚP VỚI CSDL
    private String password;

    @Column(name = "role")
    private String role;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resident_id") // KHỚP VỚI CSDL
    private Resident resident;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "staff_id") // KHỚP VỚI CSDL
    private Staff staff;
}
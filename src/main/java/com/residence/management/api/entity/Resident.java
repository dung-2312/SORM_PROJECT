package com.residence.management.api.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "residents") // KHỚP VỚI CSDL
@Getter
@Setter
public class Resident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resident_id") // KHỚP VỚI CSDL
    private Integer id;

    @Column(name = "full_name") // KHỚP VỚI CSDL
    private String fullName;

    @Column(name = "date_of_birth") // KHỚP VỚI CSDL
    private LocalDate dateOfBirth;

    @Column(name = "gender")
    private String gender;

    @Column(name = "phone")
    private String phone;

    @Column(name = "email")
    private String email;

    @Column(name = "role")
    private String role;

    @Column(name = "id_number") // KHỚP VỚI CSDL
    private String idNumber;

    @Column(name = "check_in_date") // KHỚP VỚI CSDL
    private LocalDate checkInDate;

    @Column(name = "check_out_date") // KHỚP VỚI CSDL
    private LocalDate checkOutDate;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relationships
    @OneToMany(mappedBy = "resident", fetch = FetchType.LAZY)
    private List<Booking> bookings;

    @OneToMany(mappedBy = "resident", fetch = FetchType.LAZY)
    private List<Review> reviews;
}
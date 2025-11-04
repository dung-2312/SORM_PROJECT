package com.residence.management.api.entity;

import java.math.BigDecimal;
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
@Table(name = "rooms") // KHỚP VỚI CSDL
@Getter
@Setter
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id") // KHỚP VỚI CSDL
    private Integer id;

    @Column(name = "room_number") // KHỚP VỚI CSDL
    private String roomNumber;

    @Column(name = "building")
    private String building;

    @Column(name = "room_type") // KHỚP VỚI CSDL
    private String roomType;

    @Column(name = "status")
    private String status;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "price_per_month") // KHỚP VỚI CSDL
    private BigDecimal pricePerMonth;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "amenities", columnDefinition = "TEXT")
    private String amenities;

    @Column(name = "price_per_day", precision = 10, scale = 2)
    private BigDecimal pricePerDay;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relationships
    @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
    private List<RoomImage> images;

    @OneToMany(mappedBy = "room", fetch = FetchType.LAZY)
    private List<RoomFeature> features;
}
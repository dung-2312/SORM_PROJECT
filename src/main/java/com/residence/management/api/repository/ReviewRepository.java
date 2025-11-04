package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {

    List<Review> findByResidentId(Integer residentId);

    List<Review> findByBookingId(Integer bookingId);

    @Query("SELECT r FROM Review r WHERE r.booking.room.id = :roomId")
    List<Review> findByRoomId(@Param("roomId") Integer roomId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.booking.room.id = :roomId")
    Double getAverageRatingByRoomId(@Param("roomId") Integer roomId);

    @Query("SELECT COUNT(r) FROM Review r WHERE r.booking.room.id = :roomId")
    Long countReviewsByRoomId(@Param("roomId") Integer roomId);

    @Query("SELECT r FROM Review r WHERE r.rating >= :minRating ORDER BY r.createdAt DESC")
    List<Review> findByRatingGreaterThanEqualOrderByCreatedAtDesc(@Param("minRating") Integer minRating);
}


package com.residence.management.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    List<Payment> findByBookingId(Integer bookingId);

    Optional<Payment> findByTransactionId(String transactionId);

    List<Payment> findByPaymentStatus(Payment.PaymentStatus paymentStatus);

    @Query("SELECT p FROM Payment p WHERE p.booking.resident.id = :residentId")
    List<Payment> findByResidentId(@Param("residentId") Integer residentId);

    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.paymentStatus = 'SUCCESS' AND p.booking.room.id = :roomId")
    Double getTotalRevenueByRoom(@Param("roomId") Integer roomId);

    @Query("SELECT COUNT(p) FROM Payment p WHERE p.paymentStatus = 'SUCCESS'")
    Long countSuccessfulPayments();
}


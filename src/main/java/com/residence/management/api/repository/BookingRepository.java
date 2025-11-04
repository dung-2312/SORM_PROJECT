package com.residence.management.api.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {

    Optional<Booking> findByBookingCode(String bookingCode);

    List<Booking> findByResidentId(Integer residentId);

    List<Booking> findByRoomId(Integer roomId);

    List<Booking> findByStatus(Booking.BookingStatus status);

    List<Booking> findByPaymentStatus(Booking.PaymentStatus paymentStatus);

    @Query("SELECT b FROM Booking b WHERE b.checkInDate <= :checkOutDate AND b.checkOutDate >= :checkInDate AND b.status IN ('CONFIRMED', 'COMPLETED')")
    List<Booking> findConflictingBookings(@Param("checkInDate") LocalDate checkInDate, 
                                         @Param("checkOutDate") LocalDate checkOutDate);

    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId AND b.checkInDate <= :checkOutDate AND b.checkOutDate >= :checkInDate AND b.status IN ('CONFIRMED', 'COMPLETED')")
    List<Booking> findConflictingBookingsForRoom(@Param("roomId") Integer roomId,
                                                 @Param("checkInDate") LocalDate checkInDate, 
                                                 @Param("checkOutDate") LocalDate checkOutDate);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.resident.id = :residentId AND b.status = 'CONFIRMED'")
    Long countConfirmedBookingsByResident(@Param("residentId") Integer residentId);

    @Query("SELECT b FROM Booking b WHERE b.createdAt >= :startDate AND b.createdAt <= :endDate")
    List<Booking> findBookingsByDateRange(@Param("startDate") java.time.LocalDateTime startDate, 
                                         @Param("endDate") java.time.LocalDateTime endDate);
}

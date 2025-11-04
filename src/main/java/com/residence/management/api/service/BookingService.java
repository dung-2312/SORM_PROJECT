package com.residence.management.api.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.residence.management.api.entity.Booking;
import com.residence.management.api.entity.Resident;
import com.residence.management.api.entity.Room;
import com.residence.management.api.repository.BookingRepository;
import com.residence.management.api.repository.ResidentRepository;
import com.residence.management.api.repository.RoomRepository;
import com.residence.management.api.controller.BookingController.BookingRequest;

@Service
@Transactional
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ResidentRepository residentRepository;

    @Autowired
    private RoomRepository roomRepository;

    public Booking createBooking(BookingRequest request) {
        // Validate resident exists
        Resident resident = residentRepository.findById(request.getResidentId())
            .orElseThrow(() -> new RuntimeException("Resident not found"));

        // Validate room exists
        Room room = roomRepository.findById(request.getRoomId())
            .orElseThrow(() -> new RuntimeException("Room not found"));

        // Check room availability
        LocalDate checkInDate = LocalDate.parse(request.getCheckInDate());
        LocalDate checkOutDate = LocalDate.parse(request.getCheckOutDate());
        
        if (!checkRoomAvailability(request.getRoomId(), checkInDate, checkOutDate)) {
            throw new RuntimeException("Room is not available for the selected dates");
        }

        // Calculate total amount
        BigDecimal totalAmount = calculateTotalAmount(room, checkInDate, checkOutDate, request.getGuests());

        // Create booking
        Booking booking = new Booking();
        booking.setBookingCode(generateBookingCode());
        booking.setResident(resident);
        booking.setRoom(room);
        booking.setCheckInDate(checkInDate);
        booking.setCheckOutDate(checkOutDate);
        booking.setGuests(request.getGuests());
        booking.setTotalAmount(totalAmount);
        booking.setStatus(Booking.BookingStatus.PENDING);
        booking.setPaymentMethod(request.getPaymentMethod());
        booking.setPaymentStatus(Booking.PaymentStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUpdatedAt(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Integer id) {
        return bookingRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking getBookingByCode(String bookingCode) {
        return bookingRepository.findByBookingCode(bookingCode)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public List<Booking> getBookingsByResident(Integer residentId) {
        return bookingRepository.findByResidentId(residentId);
    }

    public List<Booking> getBookingsByRoom(Integer roomId) {
        return bookingRepository.findByRoomId(roomId);
    }

    public Booking updateBooking(Integer id, BookingRequest request) {
        Booking booking = getBookingById(id);
        
        // Update fields
        if (request.getCheckInDate() != null) {
            booking.setCheckInDate(LocalDate.parse(request.getCheckInDate()));
        }
        if (request.getCheckOutDate() != null) {
            booking.setCheckOutDate(LocalDate.parse(request.getCheckOutDate()));
        }
        if (request.getGuests() != null) {
            booking.setGuests(request.getGuests());
        }
        if (request.getPaymentMethod() != null) {
            booking.setPaymentMethod(request.getPaymentMethod());
        }

        // Recalculate total amount
        BigDecimal totalAmount = calculateTotalAmount(booking.getRoom(), booking.getCheckInDate(), booking.getCheckOutDate(), booking.getGuests());
        booking.setTotalAmount(totalAmount);
        booking.setUpdatedAt(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Integer id) {
        Booking booking = getBookingById(id);
        
        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }
        
        if (booking.getStatus() == Booking.BookingStatus.COMPLETED) {
            throw new RuntimeException("Cannot cancel completed booking");
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking.setUpdatedAt(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    public Booking confirmBooking(Integer id) {
        Booking booking = getBookingById(id);
        
        if (booking.getStatus() != Booking.BookingStatus.PENDING) {
            throw new RuntimeException("Only pending bookings can be confirmed");
        }

        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        booking.setUpdatedAt(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    public void deleteBooking(Integer id) {
        Booking booking = getBookingById(id);
        
        if (booking.getStatus() == Booking.BookingStatus.CONFIRMED || 
            booking.getStatus() == Booking.BookingStatus.COMPLETED) {
            throw new RuntimeException("Cannot delete confirmed or completed booking");
        }

        bookingRepository.delete(booking);
    }

    public boolean checkRoomAvailability(Integer roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        List<Booking> conflictingBookings = bookingRepository.findConflictingBookingsForRoom(roomId, checkInDate, checkOutDate);
        return conflictingBookings.isEmpty();
    }

    private BigDecimal calculateTotalAmount(Room room, LocalDate checkInDate, LocalDate checkOutDate, Integer guests) {
        long nights = checkInDate.until(checkOutDate).getDays();
        BigDecimal pricePerDay = room.getPricePerDay() != null ? room.getPricePerDay() : room.getPricePerMonth().divide(BigDecimal.valueOf(30));
        BigDecimal baseAmount = pricePerDay.multiply(BigDecimal.valueOf(nights));
        
        // Apply discount for first-time users (10%)
        // This would need to be implemented based on business logic
        
        // Add taxes and fees (13%)
        BigDecimal taxRate = BigDecimal.valueOf(0.13);
        BigDecimal taxAmount = baseAmount.multiply(taxRate);
        
        return baseAmount.add(taxAmount);
    }

    private String generateBookingCode() {
        return "FPT" + System.currentTimeMillis();
    }
}

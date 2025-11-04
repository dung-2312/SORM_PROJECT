package com.residence.management.api.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.residence.management.api.entity.Booking;
import com.residence.management.api.entity.Payment;
import com.residence.management.api.repository.BookingRepository;
import com.residence.management.api.repository.PaymentRepository;
import com.residence.management.api.controller.PaymentController.PaymentRequest;

@Service
@Transactional
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public Payment createPayment(PaymentRequest request) {
        // Validate booking exists
        Booking booking = bookingRepository.findById(request.getBookingId())
            .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Create payment
        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(new BigDecimal(request.getAmount()));
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus(Payment.PaymentStatus.PENDING);
        payment.setCreatedAt(LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Integer id) {
        return paymentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public List<Payment> getPaymentsByBooking(Integer bookingId) {
        return paymentRepository.findByBookingId(bookingId);
    }

    public Payment getPaymentByTransactionId(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment updatePaymentStatus(Integer id, String status, String transactionId) {
        Payment payment = getPaymentById(id);
        
        payment.setPaymentStatus(Payment.PaymentStatus.valueOf(status.toUpperCase()));
        if (transactionId != null) {
            payment.setTransactionId(transactionId);
        }
        if (status.equalsIgnoreCase("SUCCESS")) {
            payment.setPaymentDate(LocalDateTime.now());
        }

        return paymentRepository.save(payment);
    }

    public Payment processPaymentSuccess(Integer id, String transactionId) {
        Payment payment = getPaymentById(id);
        
        if (payment.getPaymentStatus() != Payment.PaymentStatus.PENDING) {
            throw new RuntimeException("Payment is not in pending status");
        }

        payment.setPaymentStatus(Payment.PaymentStatus.SUCCESS);
        payment.setTransactionId(transactionId);
        payment.setPaymentDate(LocalDateTime.now());

        // Update booking payment status
        Booking booking = payment.getBooking();
        booking.setPaymentStatus(Booking.PaymentStatus.PAID);
        bookingRepository.save(booking);

        return paymentRepository.save(payment);
    }

    public Payment processPaymentFailure(Integer id, String reason) {
        Payment payment = getPaymentById(id);
        
        payment.setPaymentStatus(Payment.PaymentStatus.FAILED);
        
        // Update booking payment status
        Booking booking = payment.getBooking();
        booking.setPaymentStatus(Booking.PaymentStatus.FAILED);
        bookingRepository.save(booking);

        return paymentRepository.save(payment);
    }

    public Payment processRefund(Integer id, String amount, String reason) {
        Payment payment = getPaymentById(id);
        
        if (payment.getPaymentStatus() != Payment.PaymentStatus.SUCCESS) {
            throw new RuntimeException("Only successful payments can be refunded");
        }

        // Create refund payment record
        Payment refundPayment = new Payment();
        refundPayment.setBooking(payment.getBooking());
        refundPayment.setAmount(new BigDecimal(amount).negate()); // Negative amount for refund
        refundPayment.setPaymentMethod(payment.getPaymentMethod());
        refundPayment.setPaymentStatus(Payment.PaymentStatus.SUCCESS);
        refundPayment.setTransactionId("REFUND_" + UUID.randomUUID().toString());
        refundPayment.setPaymentDate(LocalDateTime.now());
        refundPayment.setCreatedAt(LocalDateTime.now());

        // Update original booking payment status
        Booking booking = payment.getBooking();
        booking.setPaymentStatus(Booking.PaymentStatus.REFUNDED);
        bookingRepository.save(booking);

        return paymentRepository.save(refundPayment);
    }

    public List<Payment> getPaymentsByResident(Integer residentId) {
        return paymentRepository.findByResidentId(residentId);
    }

    public Double getTotalRevenueByRoom(Integer roomId) {
        return paymentRepository.getTotalRevenueByRoom(roomId);
    }

    public Long countSuccessfulPayments() {
        return paymentRepository.countSuccessfulPayments();
    }
}


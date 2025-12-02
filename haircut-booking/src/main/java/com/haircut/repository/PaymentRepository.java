package com.haircut.repository;

import com.haircut.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Payment findByBookingId(Long bookingId);

    List<Payment> findByPaymentStatus(Payment.PaymentStatus status);

    List<Payment> findByPaymentMethod(Payment.PaymentMethod method);

    List<Payment> findByTransactionId(String transactionId);

    List<Payment> findByPaymentDateBetween(java.time.LocalDateTime start, java.time.LocalDateTime end);
}
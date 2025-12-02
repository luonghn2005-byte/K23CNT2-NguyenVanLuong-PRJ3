package com.haircut.repository;

import com.haircut.model.Booking;
import com.haircut.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByCustomer(User customer);

    List<Booking> findByBarberId(Long barberId);

    List<Booking> findByBookingDate(LocalDate date);

    List<Booking> findByStatus(Booking.BookingStatus status);

    List<Booking> findByCustomerIdAndStatus(Long customerId, Booking.BookingStatus status);

    List<Booking> findByBookingDateBetween(LocalDate startDate, LocalDate endDate);

    // THÊM METHOD NÀY
    List<Booking> findByBookingDateAfter(LocalDate date);
}
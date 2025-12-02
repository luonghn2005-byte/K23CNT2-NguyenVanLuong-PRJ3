package com.haircut.repository;

import com.haircut.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByBarberId(Long barberId);

    List<Review> findByCustomerId(Long customerId);

    List<Review> findByRating(Integer rating);

    List<Review> findByRatingGreaterThanEqual(Integer minRating);

    Review findByBookingId(Long bookingId);
}
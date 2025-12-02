package com.haircut.repository;

import com.haircut.model.Barber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BarberRepository extends JpaRepository<Barber, Long> {

    Barber findByUserId(Long userId);

    List<Barber> findByIsAvailableTrue();

    List<Barber> findBySpecialtyContainingIgnoreCase(String specialty);

    List<Barber> findByExperienceYearsGreaterThanEqual(Integer years);

    List<Barber> findByRatingGreaterThanEqual(Double minRating);
}
package com.haircut.repository;

import com.haircut.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    Optional<Promotion> findByCode(String code);

    List<Promotion> findByIsActiveTrue();

    List<Promotion> findByIsActiveTrueAndEndDateAfter(LocalDate date);

    List<Promotion> findByDiscountType(Promotion.DiscountType discountType);

    List<Promotion> findByStartDateBeforeAndEndDateAfter(LocalDate start, LocalDate end);
}
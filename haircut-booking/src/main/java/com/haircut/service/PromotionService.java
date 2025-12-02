package com.haircut.service;

import com.haircut.model.Promotion;
import com.haircut.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }

    public List<Promotion> getActivePromotions() {
        return promotionRepository.findByIsActiveTrue();
    }

    public List<Promotion> getAvailablePromotions() {
        LocalDate today = LocalDate.now();
        return promotionRepository.findByIsActiveTrueAndEndDateAfter(today);
    }

    public Optional<Promotion> getPromotionByCode(String code) {
        return promotionRepository.findByCode(code);
    }

    public Optional<Promotion> getPromotionById(Long id) {
        return promotionRepository.findById(id);
    }

    public Promotion savePromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    public void deletePromotion(Long id) {
        promotionRepository.deleteById(id);
    }

    public List<Promotion> getPromotionsByType(Promotion.DiscountType discountType) {
        return promotionRepository.findByDiscountType(discountType);
    }

    public void incrementUsageCount(String code) {
        Optional<Promotion> promotionOpt = promotionRepository.findByCode(code);
        if (promotionOpt.isPresent()) {
            Promotion promotion = promotionOpt.get();
            promotion.setUsedCount(promotion.getUsedCount() + 1);
            promotionRepository.save(promotion);
        }
    }

    public boolean isValidPromotion(String code) {
        Optional<Promotion> promotionOpt = promotionRepository.findByCode(code);
        if (promotionOpt.isEmpty()) return false;

        Promotion promotion = promotionOpt.get();
        LocalDate today = LocalDate.now();

        return promotion.getIsActive() &&
                !today.isBefore(promotion.getStartDate()) &&
                !today.isAfter(promotion.getEndDate()) &&
                (promotion.getUsageLimit() == null ||
                        promotion.getUsedCount() < promotion.getUsageLimit());
    }
}
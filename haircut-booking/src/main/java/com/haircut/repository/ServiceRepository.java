package com.haircut.repository;

import com.haircut.model.HaircutService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<HaircutService, Long> {

    List<HaircutService> findByCategory(String category);

    List<HaircutService> findByIsAvailableTrue();

    List<HaircutService> findByNameContainingIgnoreCase(String keyword);

    // THÊM METHOD NÀY - thay cho findByCategoryObjId
    List<HaircutService> findByCategoryId(Long categoryId);

    List<HaircutService> findByPriceBetween(Double minPrice, Double maxPrice);
}
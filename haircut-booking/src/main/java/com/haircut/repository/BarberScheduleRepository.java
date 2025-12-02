package com.haircut.repository;

import com.haircut.model.BarberSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BarberScheduleRepository extends JpaRepository<BarberSchedule, Long> {

    List<BarberSchedule> findByBarberId(Long barberId);

    List<BarberSchedule> findByBarberIdAndDayOfWeek(Long barberId, Integer dayOfWeek);

    List<BarberSchedule> findByBarberIdAndIsActiveTrue(Long barberId);

    List<BarberSchedule> findByIsActiveTrue();

    List<BarberSchedule> findByDayOfWeekAndIsActiveTrue(Integer dayOfWeek);
}
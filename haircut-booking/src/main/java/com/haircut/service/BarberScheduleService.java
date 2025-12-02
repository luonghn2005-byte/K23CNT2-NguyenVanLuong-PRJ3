package com.haircut.service;

import com.haircut.model.BarberSchedule;
import com.haircut.repository.BarberScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class BarberScheduleService {

    @Autowired
    private BarberScheduleRepository barberScheduleRepository;

    public List<BarberSchedule> getAllSchedules() {
        return barberScheduleRepository.findAll();
    }

    public List<BarberSchedule> getSchedulesByBarberId(Long barberId) {
        return barberScheduleRepository.findByBarberId(barberId);
    }

    public List<BarberSchedule> getActiveSchedulesByBarberId(Long barberId) {
        return barberScheduleRepository.findByBarberIdAndIsActiveTrue(barberId);
    }

    public BarberSchedule getScheduleByBarberAndDay(Long barberId, Integer dayOfWeek) {
        List<BarberSchedule> schedules = barberScheduleRepository
                .findByBarberIdAndDayOfWeek(barberId, dayOfWeek);
        return schedules.isEmpty() ? null : schedules.get(0);
    }

    public Optional<BarberSchedule> getScheduleById(Long id) {
        return barberScheduleRepository.findById(id);
    }

    public BarberSchedule saveSchedule(BarberSchedule schedule) {
        return barberScheduleRepository.save(schedule);
    }

    public void deleteSchedule(Long id) {
        barberScheduleRepository.deleteById(id);
    }

    public boolean isBarberAvailableAt(Long barberId, Integer dayOfWeek, LocalTime time) {
        List<BarberSchedule> schedules = barberScheduleRepository
                .findByBarberIdAndDayOfWeek(barberId, dayOfWeek);

        if (schedules.isEmpty()) return false;

        BarberSchedule schedule = schedules.get(0);
        return schedule.getIsActive() &&
                !time.isBefore(schedule.getStartTime()) &&
                !time.isAfter(schedule.getEndTime());
    }

    public List<BarberSchedule> getActiveSchedules() {
        return barberScheduleRepository.findByIsActiveTrue();
    }

    public List<BarberSchedule> getSchedulesByDay(Integer dayOfWeek) {
        return barberScheduleRepository.findByDayOfWeekAndIsActiveTrue(dayOfWeek);
    }
}
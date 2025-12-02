package com.haircut.service;

import com.haircut.model.Barber;
import com.haircut.repository.BarberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BarberService {

    @Autowired
    private BarberRepository barberRepository;

    public List<Barber> getAllBarbers() {
        return barberRepository.findAll();
    }

    public List<Barber> getAvailableBarbers() {
        return barberRepository.findByIsAvailableTrue();
    }

    public Optional<Barber> getBarberById(Long id) {
        return barberRepository.findById(id);
    }

    public Barber getBarberByUserId(Long userId) {
        return barberRepository.findByUserId(userId);
    }

    public Barber saveBarber(Barber barber) {
        return barberRepository.save(barber);
    }

    public void deleteBarber(Long id) {
        barberRepository.deleteById(id);
    }

    public List<Barber> searchBarbersBySpecialty(String specialty) {
        return barberRepository.findBySpecialtyContainingIgnoreCase(specialty);
    }

    public List<Barber> getBarbersByExperience(Integer minYears) {
        return barberRepository.findByExperienceYearsGreaterThanEqual(minYears);
    }

    public List<Barber> getBarbersByRating(Double minRating) {
        return barberRepository.findByRatingGreaterThanEqual(minRating);
    }
}
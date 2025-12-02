package com.haircut.service;

import com.haircut.model.HaircutService;
import com.haircut.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    public List<HaircutService> getAllServices() {
        return serviceRepository.findAll();
    }

    public List<HaircutService> getAvailableServices() {
        return serviceRepository.findByIsAvailableTrue();
    }

    public Optional<HaircutService> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }

    public HaircutService saveService(HaircutService service) {
        return serviceRepository.save(service);
    }

    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }

    public List<HaircutService> getServicesByCategory(String category) {
        return serviceRepository.findByCategory(category);
    }

    public List<HaircutService> searchServicesByName(String keyword) {
        return serviceRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<HaircutService> getServicesByPriceRange(Double minPrice, Double maxPrice) {
        return serviceRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public List<HaircutService> getServicesByCategoryId(Long categoryId) {
        return serviceRepository.findAll();
    }
}
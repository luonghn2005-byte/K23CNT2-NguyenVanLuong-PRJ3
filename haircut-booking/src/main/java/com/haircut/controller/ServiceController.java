package com.haircut.controller;

import com.haircut.model.HaircutService;
import com.haircut.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api/services")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    @GetMapping
    public String getAllServices(Model model) {
        List<HaircutService> services = serviceService.getAllServices();
        model.addAttribute("services", services);
        return "services/list";
    }

    @GetMapping("/available")
    public String getAvailableServices(Model model) {
        List<HaircutService> services = serviceService.getAvailableServices();
        model.addAttribute("services", services);
        return "services/available";
    }

    @GetMapping("/{id}")
    public String getServiceById(@PathVariable Long id, Model model) {
        Optional<HaircutService> service = serviceService.getServiceById(id);
        if (service.isPresent()) {
            model.addAttribute("service", service.get());
            return "services/detail";
        } else {
            model.addAttribute("error", "Dịch vụ không tồn tại");
            return "error";
        }
    }

    @GetMapping("/category/{category}")
    public String getServicesByCategory(@PathVariable String category, Model model) {
        List<HaircutService> services = serviceService.getServicesByCategory(category);
        model.addAttribute("services", services);
        model.addAttribute("category", category);
        return "services/category";
    }

    @GetMapping("/search")
    public String searchServices(@RequestParam String keyword, Model model) {
        List<HaircutService> services = serviceService.searchServicesByName(keyword);
        model.addAttribute("services", services);
        model.addAttribute("keyword", keyword);
        return "services/search";
    }
}
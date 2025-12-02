package com.haircut.controller;

import com.haircut.model.Barber;
import com.haircut.service.BarberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/barbers")
public class BarberController {

    @Autowired
    private BarberService barberService;

    @GetMapping
    public String getAllBarbers(Model model) {
        List<Barber> barbers = barberService.getAllBarbers();
        model.addAttribute("barbers", barbers);
        model.addAttribute("title", "Danh sách thợ cắt tóc");
        return "barbers/list";
    }

    @GetMapping("/available")
    public String getAvailableBarbers(Model model) {
        List<Barber> barbers = barberService.getAvailableBarbers();
        model.addAttribute("barbers", barbers);
        model.addAttribute("title", "Thợ đang có sẵn");
        return "barbers/available";
    }

    @GetMapping("/{id}")
    public String getBarberById(@PathVariable Long id, Model model) {
        Optional<Barber> barber = barberService.getBarberById(id);
        if (barber.isPresent()) {
            model.addAttribute("barber", barber.get());
            return "barbers/detail";
        } else {
            model.addAttribute("error", "Thợ cắt tóc không tồn tại");
            return "error";
        }
    }

    @GetMapping("/specialty/{specialty}")
    public String getBarbersBySpecialty(@PathVariable String specialty, Model model) {
        List<Barber> barbers = barberService.searchBarbersBySpecialty(specialty);
        model.addAttribute("barbers", barbers);
        model.addAttribute("specialty", specialty);
        return "barbers/by-specialty";
    }

    @GetMapping("/experience/{years}")
    public String getBarbersByExperience(@PathVariable Integer years, Model model) {
        List<Barber> barbers = barberService.getBarbersByExperience(years);
        model.addAttribute("barbers", barbers);
        model.addAttribute("minYears", years);
        return "barbers/by-experience";
    }

    @GetMapping("/rating/{minRating}")
    public String getBarbersByRating(@PathVariable Double minRating, Model model) {
        List<Barber> barbers = barberService.getBarbersByRating(minRating);
        model.addAttribute("barbers", barbers);
        model.addAttribute("minRating", minRating);
        return "barbers/by-rating";
    }
}
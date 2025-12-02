package com.haircut.controller;

import com.haircut.model.HaircutService;
import com.haircut.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ServiceService serviceService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Barber Shop - Đặt lịch cắt tóc online");
        model.addAttribute("message", "Chào mừng đến với tiệm cắt tóc chuyên nghiệp");

        // Lấy danh sách dịch vụ nổi bật
        List<HaircutService> services = serviceService.getAvailableServices();
        model.addAttribute("services", services);

        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "Giới thiệu về chúng tôi");
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Liên hệ");
        return "contact";
    }

    @GetMapping("/services")
    public String services(Model model) {
        List<HaircutService> services = serviceService.getAllServices();
        model.addAttribute("services", services);
        model.addAttribute("title", "Dịch vụ của chúng tôi");
        return "services";
    }
}
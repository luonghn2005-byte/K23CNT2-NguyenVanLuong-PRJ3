package com.haircut.controller;

import com.haircut.model.*;
import com.haircut.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;  // THÊM IMPORT NÀY

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BarberService barberService;

    @Autowired
    private ServiceService serviceService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Thống kê
        long totalUsers = userService.getAllUsers().size();
        long totalBookings = bookingService.getAllBookings().size();
        long totalBarbers = barberService.getAllBarbers().size();
        long totalServices = serviceService.getAllServices().size();

        List<Booking> todayBookings = bookingService.getTodayBookings();
        List<Feedback> pendingFeedbacks = feedbackService.getPendingFeedbacks();

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalBookings", totalBookings);
        model.addAttribute("totalBarbers", totalBarbers);
        model.addAttribute("totalServices", totalServices);
        model.addAttribute("todayBookings", todayBookings);
        model.addAttribute("pendingFeedbacks", pendingFeedbacks);

        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "admin/users";
    }

    @GetMapping("/bookings")
    public String manageBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        return "admin/bookings";
    }

    @PostMapping("/bookings/{id}/update-status")
    public String updateBookingStatus(@PathVariable Long id,
                                      @RequestParam String status,
                                      Model model) {
        Optional<Booking> bookingOpt = bookingService.getBookingById(id);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            booking.setStatus(Booking.BookingStatus.valueOf(status.toUpperCase()));
            bookingService.saveBooking(booking);

            model.addAttribute("message", "Cập nhật trạng thái thành công");
        } else {
            model.addAttribute("error", "Không tìm thấy đơn đặt lịch");
        }
        return "redirect:/admin/bookings";
    }

    @GetMapping("/services")
    public String manageServices(Model model) {
        List<HaircutService> services = serviceService.getAllServices();
        model.addAttribute("services", services);
        return "admin/services";
    }

    @GetMapping("/payments")
    public String managePayments(Model model) {
        List<Payment> payments = paymentService.getAllPayments();
        model.addAttribute("payments", payments);
        return "admin/payments";
    }

    @GetMapping("/feedbacks")
    public String manageFeedbacks(Model model) {
        List<Feedback> feedbacks = feedbackService.getAllFeedbacks();
        model.addAttribute("feedbacks", feedbacks);
        return "admin/feedbacks";
    }

    @PostMapping("/feedbacks/{id}/respond")
    public String respondToFeedback(@PathVariable Long id,
                                    @RequestParam String response,
                                    Model model) {
        // Giả sử adminId = 1 (admin đầu tiên)
        Feedback updated = feedbackService.respondToFeedback(id, response, 1L);
        if (updated != null) {
            model.addAttribute("message", "Đã phản hồi feedback");
        } else {
            model.addAttribute("error", "Không tìm thấy feedback");
        }
        return "redirect:/admin/feedbacks";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        LocalDate today = LocalDate.now();
        LocalDate startOfMonth = today.withDayOfMonth(1);
        LocalDate endOfMonth = today.withDayOfMonth(today.lengthOfMonth());

        // Lấy bookings tháng này
        List<Booking> monthlyBookings = bookingService.getAllBookings().stream()
                .filter(b -> !b.getBookingDate().isBefore(startOfMonth) &&
                        !b.getBookingDate().isAfter(endOfMonth))
                .toList();

        model.addAttribute("monthlyBookings", monthlyBookings);
        model.addAttribute("startDate", startOfMonth);
        model.addAttribute("endDate", endOfMonth);

        return "admin/reports";
    }
}
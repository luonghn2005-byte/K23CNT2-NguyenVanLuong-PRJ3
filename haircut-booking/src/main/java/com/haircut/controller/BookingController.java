package com.haircut.controller;

import com.haircut.model.Booking;
import com.haircut.model.HaircutService;
import com.haircut.model.User;
import com.haircut.service.BookingService;
import com.haircut.service.ServiceService;
import com.haircut.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private ServiceService serviceService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String getAllBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("title", "Tất cả đơn đặt lịch");
        return "bookings/list";
    }

    @GetMapping("/new")
    public String showBookingForm(Model model) {
        // Lấy danh sách dịch vụ để chọn
        List<HaircutService> services = serviceService.getAvailableServices();
        // Lấy danh sách khách hàng (tạm thời)
        List<User> customers = userService.getUsersByRole(User.Role.CUSTOMER);

        model.addAttribute("booking", new Booking());
        model.addAttribute("services", services);
        model.addAttribute("customers", customers);
        model.addAttribute("today", LocalDate.now());

        return "bookings/form";
    }

    @PostMapping("/create")
    public String createBooking(@ModelAttribute Booking booking, Model model) {
        try {
            // Tính end time dựa trên duration của service
            Optional<HaircutService> serviceOpt = serviceService.getServiceById(booking.getService().getId());
            if (serviceOpt.isPresent()) {
                HaircutService service = serviceOpt.get();
                LocalTime endTime = booking.getStartTime().plusMinutes(service.getDurationMinutes());
                booking.setEndTime(endTime);

                // Tính total price
                booking.setTotalPrice(service.getPrice());
            }

            booking.setStatus(Booking.BookingStatus.PENDING);
            Booking savedBooking = bookingService.saveBooking(booking);

            model.addAttribute("message", "Đặt lịch thành công! Mã đơn: " + savedBooking.getId());
            return "bookings/success";
        } catch (Exception e) {
            model.addAttribute("error", "Lỗi khi đặt lịch: " + e.getMessage());
            return "bookings/error";
        }
    }

    @GetMapping("/{id}")
    public String getBookingById(@PathVariable Long id, Model model) {
        Optional<Booking> booking = bookingService.getBookingById(id);
        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
            return "bookings/detail";
        } else {
            model.addAttribute("error", "Đơn đặt lịch không tồn tại");
            return "error";
        }
    }

    @GetMapping("/today")
    public String getTodayBookings(Model model) {
        List<Booking> bookings = bookingService.getTodayBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("title", "Đơn đặt lịch hôm nay");
        return "bookings/list";
    }

    @GetMapping("/upcoming")
    public String getUpcomingBookings(Model model) {
        List<Booking> bookings = bookingService.getUpcomingBookings();
        model.addAttribute("bookings", bookings);
        model.addAttribute("title", "Đơn đặt lịch sắp tới");
        return "bookings/list";
    }

    @GetMapping("/status/{status}")
    public String getBookingsByStatus(@PathVariable String status, Model model) {
        Booking.BookingStatus bookingStatus = Booking.BookingStatus.valueOf(status.toUpperCase());
        List<Booking> bookings = bookingService.getBookingsByStatus(bookingStatus);
        model.addAttribute("bookings", bookings);
        model.addAttribute("status", status);
        return "bookings/by-status";
    }

    @PostMapping("/{id}/cancel")
    public String cancelBooking(@PathVariable Long id, Model model) {
        Optional<Booking> bookingOpt = bookingService.getBookingById(id);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            booking.setStatus(Booking.BookingStatus.CANCELLED);
            bookingService.saveBooking(booking);

            model.addAttribute("message", "Đã hủy đơn đặt lịch #" + id);
            return "bookings/success";
        } else {
            model.addAttribute("error", "Không tìm thấy đơn đặt lịch");
            return "bookings/error";
        }
    }
}
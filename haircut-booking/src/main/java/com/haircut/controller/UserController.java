package com.haircut.controller;

import com.haircut.model.User;
import com.haircut.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String getAllUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        model.addAttribute("title", "Quản lý người dùng");
        return "users/list";
    }

    @GetMapping("/{id}")
    public String getUserById(@PathVariable Long id, Model model) {
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            model.addAttribute("user", user.get());
            return "users/detail";
        } else {
            model.addAttribute("error", "Người dùng không tồn tại");
            return "error";
        }
    }

    @GetMapping("/role/{role}")
    public String getUsersByRole(@PathVariable String role, Model model) {
        User.Role userRole = User.Role.valueOf(role.toUpperCase());
        List<User> users = userService.getUsersByRole(userRole);
        model.addAttribute("users", users);
        model.addAttribute("role", role);
        return "users/by-role";
    }

    @GetMapping("/search")
    public String searchUsers(@RequestParam String keyword, Model model) {
        List<User> users = userService.searchUsersByName(keyword);
        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        return "users/search";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("title", "Đăng ký tài khoản");
        return "users/register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        try {
            // Kiểm tra username tồn tại
            if (userService.existsByUsername(user.getUsername())) {
                model.addAttribute("error", "Username đã tồn tại");
                return "users/register";
            }

            // Kiểm tra email tồn tại
            if (userService.existsByEmail(user.getEmail())) {
                model.addAttribute("error", "Email đã được sử dụng");
                return "users/register";
            }

            User savedUser = userService.saveUser(user);
            model.addAttribute("message", "Đăng ký thành công! Xin chào " + savedUser.getFullName());
            return "users/success";
        } catch (Exception e) {
            model.addAttribute("error", "Lỗi đăng ký: " + e.getMessage());
            return "users/register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("title", "Đăng nhập");
        return "users/login";
    }
}
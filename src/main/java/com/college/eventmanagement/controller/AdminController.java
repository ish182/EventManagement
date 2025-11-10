package com.college.eventmanagement.controller;

import com.college.eventmanagement.model.User;
import com.college.eventmanagement.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final EventService eventService;

    public AdminController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/admin/dashboard")
    public String showAdminDashboard(HttpSession session, Model model) {

        // ✅ Debug line to check session
        System.out.println(">>> Checking session for loggedInUser...");

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            System.out.println(">>> No user found in session!");
            return "redirect:/login";
        }

        System.out.println(">>> Logged in as: " + loggedInUser.getEmail() + " | Role: " + loggedInUser.getRole());

        // ✅ Ensure only admins can access
        if (!"ADMIN".equalsIgnoreCase(loggedInUser.getRole())) {
            System.out.println(">>> Not an admin! Redirecting...");
            return "redirect:/login";
        }

        // Add info to dashboard
        model.addAttribute("user", loggedInUser);
        model.addAttribute("events", eventService.getAllEvents());

        return "admin_dashboard";
    }
}

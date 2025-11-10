package com.college.eventmanagement.controller;

import com.college.eventmanagement.model.User;
import com.college.eventmanagement.service.EventService;
import com.college.eventmanagement.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    private final EventService eventService;
    private final UserService userService;

    public UserController(EventService eventService, UserService userService) {
        this.eventService = eventService;
        this.userService = userService;
    }

    // ===================== User Dashboard =====================
    @GetMapping("/user/dashboard")
    public String showUserDashboard(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null || !"USER".equalsIgnoreCase(loggedInUser.getRole())) {
            return "redirect:/login";
        }

        model.addAttribute("user", loggedInUser);
        model.addAttribute("events", eventService.getAllEvents());
        return "user_dashboard";
    }
}

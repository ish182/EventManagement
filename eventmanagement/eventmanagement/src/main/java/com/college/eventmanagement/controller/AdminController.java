package com.college.eventmanagement.controller;

import com.college.eventmanagement.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final EventService eventService;

    public AdminController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/admin")
    public String showAdminDashboard(Model model) {
        model.addAttribute("events", eventService.getAllEvents());
        return "admin_dashboard"; // Thymeleaf page
    }
}

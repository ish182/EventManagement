package com.college.eventmanagement.controller;

import com.college.eventmanagement.model.Event;
import com.college.eventmanagement.model.User;
import com.college.eventmanagement.service.EventService;
import com.college.eventmanagement.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private final RegistrationService registrationService;
    private final EventService eventService;

    public RegistrationController(RegistrationService registrationService, EventService eventService) {
        this.registrationService = registrationService;
        this.eventService = eventService;
    }

    // ✅ Step 1: Show the registration form for a specific event
    @GetMapping("/{eventId}")
    public String showRegistrationForm(@PathVariable Long eventId, Model model) {
        Event event = eventService.getEventById(eventId);
        model.addAttribute("event", event);
        model.addAttribute("user", new User());
        return "register";  // Looks for register.html in src/main/resources/templates
    }

    // ✅ Step 2: Handle the form submission
    @PostMapping("/{eventId}")
    public String registerUser(@PathVariable Long eventId,
                               @RequestParam String name,
                               @RequestParam String email,
                               Model model) {
        registrationService.registerUser(eventId, name, email);
        model.addAttribute("message", "Registration successful! Check your email.");
        return "success";  // Looks for success.html in src/main/resources/templates
    }
}

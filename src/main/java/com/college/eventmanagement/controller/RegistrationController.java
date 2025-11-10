package com.college.eventmanagement.controller;

import com.college.eventmanagement.model.Event;
import com.college.eventmanagement.model.User;
import com.college.eventmanagement.service.EventService;
import com.college.eventmanagement.service.RegistrationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/register-event")
public class RegistrationController {

    private final RegistrationService registrationService;
    private final EventService eventService;

    public RegistrationController(RegistrationService registrationService, EventService eventService) {
        this.registrationService = registrationService;
        this.eventService = eventService;
    }

    // ✅ Step 1: Show event registration form
    @GetMapping("/{eventId}")
    public String showRegistrationForm(@PathVariable Long eventId, Model model, HttpSession session) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            // Redirect to login/signup page
            return "redirect:/auth";
        }

        Event event = eventService.getEventById(eventId);
        model.addAttribute("event", event);
        model.addAttribute("user", loggedInUser);
        return "reg"; // This is your event registration page (reg.html)
    }

    // ✅ Step 2: Handle event registration submission
    @PostMapping("/{eventId}")
    public String registerForEvent(@PathVariable Long eventId, HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/auth";
        }

        try {
            registrationService.registerUserForEvent(loggedInUser, eventId);

            model.addAttribute("user", loggedInUser);
            model.addAttribute("event", eventService.getEventById(eventId));
            model.addAttribute("message", "🎉 Registration successful for the event!");
            return "success";
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("event", eventService.getEventById(eventId));
            return "reg";
        } catch (Exception e) {
            model.addAttribute("error", "An unexpected error occurred. Please try again.");
            model.addAttribute("event", eventService.getEventById(eventId));
            return "reg";
        }
    }
}

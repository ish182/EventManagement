package com.college.eventmanagement.controller;

import com.college.eventmanagement.model.Event;
import com.college.eventmanagement.model.Registration;
import com.college.eventmanagement.model.User;
import com.college.eventmanagement.repository.EventRepository;
import com.college.eventmanagement.repository.RegistrationRepository;
import com.college.eventmanagement.repository.UserRepository;
import com.college.eventmanagement.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }
    @Autowired
    private UserRepository userRepository;


    // ✅ Show all events
    @GetMapping
    public String listEvents(Model model) {
        model.addAttribute("events", eventService.getAllEvents());
        return "events";
    }

    // ✅ Filter events by date
    @PostMapping("/filter")
    public String filterEvents(@RequestParam("startDate") String startDateStr,
                               @RequestParam("endDate") String endDateStr,
                               Model model) {

        LocalDate startDate = LocalDate.parse(startDateStr);
        LocalDate endDate = LocalDate.parse(endDateStr);

        List<Event> filteredEvents = eventService.getEventsBetweenDates(startDate, endDate);

        model.addAttribute("events", filteredEvents);
        model.addAttribute("startDate", startDateStr);
        model.addAttribute("endDate", endDateStr);

        return "events";
    }

    // ✅ Show form to add a new event (admin)
    @GetMapping("/new")
    public String showEventForm(Model model) {
        model.addAttribute("event", new Event());
        return "event_form";
    }

    // ✅ Save event
    @PostMapping
    public String saveEvent(@ModelAttribute Event event, @RequestParam("date") String dateString) {
        event.setDate(LocalDate.parse(dateString));
        eventService.saveEvent(event);
        return "redirect:/events";
    }

    // ✅ Delete event
    @GetMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return "redirect:/events";
    }

    // ✅ Register for event (user)
    @GetMapping("/register/{id}")
    public String registerForEvent(@PathVariable("id") Long eventId,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {

        User sessionUser = (User) session.getAttribute("loggedInUser");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        // ✅ Ensure user is fetched from DB to be managed by Hibernate
        Optional<User> userOpt = userRepository.findById(sessionUser.getId());
        if (userOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "User not found!");
            return "redirect:/login";
        }

        User user = userOpt.get();

        Optional<Event> eventOpt = eventRepository.findById(eventId);
        if (eventOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Event not found!");
            return "redirect:/user/dashboard";
        }

        Event event = eventOpt.get();

        // ✅ Prevent duplicate registration
        if (registrationRepository.existsByUserAndEvent(user, event)) {
            redirectAttributes.addFlashAttribute("error", "You are already registered for this event!");
        } else {
            Registration registration = new Registration(user, event);
            registrationRepository.save(registration);
            redirectAttributes.addFlashAttribute("success", "Successfully registered for the event!");
        }

        return "redirect:/user/dashboard";
    }
}


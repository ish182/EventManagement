package com.college.eventmanagement.service;

import com.college.eventmanagement.model.Event;
import com.college.eventmanagement.model.Registration;
import com.college.eventmanagement.repository.EventRepository;
import com.college.eventmanagement.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private EmailService emailService;

    // 🧩 1. Get all registrations (for admin dashboard)
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    // 🧩 2. Register a new user for an event (save + send email)
    public Registration registerUser(Long eventId, String name, String email) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        Registration registration = new Registration(name, email, event);
        registrationRepository.save(registration);

        // ✅ Send confirmation email
        emailService.sendRegistrationEmail(email, event.getTitle());

        return registration;
    }
}

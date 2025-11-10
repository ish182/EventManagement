package com.college.eventmanagement.service;

import com.college.eventmanagement.model.Event;
import com.college.eventmanagement.model.Registration;
import com.college.eventmanagement.model.User;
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

    // ✅ 1. Register a logged-in user for an event
    public Registration registerUserForEvent(User user, Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        // Prevent duplicate registration
        if (registrationRepository.existsByUserAndEvent(user, event)) {
            throw new IllegalStateException("You have already registered for this event!");
        }

        Registration registration = new Registration(user, event);
        registrationRepository.save(registration);

        // ✅ Send confirmation email
        emailService.sendRegistrationEmail(user.getEmail(), event.getTitle());

        return registration;
    }

    // ✅ 2. Get all registrations (for admin dashboard)
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    // ✅ 3. Get all registrations by event
    public List<Registration> getRegistrationsByEvent(Event event) {
        return registrationRepository.findByEvent(event);
    }

    // ✅ 4. Get all registrations by user
    public List<Registration> getRegistrationsByUser(User user) {
        return registrationRepository.findByUser(user);
    }

    // ✅ 5. Delete a registration (admin use)
    public void deleteRegistration(Long id) {
        registrationRepository.deleteById(id);
    }
}

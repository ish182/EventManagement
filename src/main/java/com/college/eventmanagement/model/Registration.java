package com.college.eventmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registration")
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 👤 Each registration belongs to a User (who registered)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // 🎫 Each registration is linked to an Event
    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    // 🕒 When the registration was done
    private LocalDateTime registrationDate;

    // 📜 Whether certificate has been issued
    private boolean certificateIssued = false;

    // ✅ Default constructor (JPA requirement)
    public Registration() {}

    // ✅ Custom constructor
    public Registration(User user, Event event) {
        this.user = user;
        this.event = event;
        this.registrationDate = LocalDateTime.now();
    }

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isCertificateIssued() {
        return certificateIssued;
    }

    public void setCertificateIssued(boolean certificateIssued) {
        this.certificateIssued = certificateIssued;
    }
}

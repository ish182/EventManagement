package com.college.eventmanagement.repository;

import com.college.eventmanagement.model.Event;
import com.college.eventmanagement.model.Registration;
import com.college.eventmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    // Find all registrations for a particular event
    List<Registration> findByEvent(Event event);

    // Find all registrations done by a particular user
    List<Registration> findByUser(User user);

    // Optional — to prevent duplicate registrations
    boolean existsByUserAndEvent(User user, Event event);
}

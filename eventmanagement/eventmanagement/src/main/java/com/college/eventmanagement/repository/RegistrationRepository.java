package com.college.eventmanagement.repository;

import com.college.eventmanagement.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}

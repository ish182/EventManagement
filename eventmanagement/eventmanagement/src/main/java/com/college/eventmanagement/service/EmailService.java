package com.college.eventmanagement.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendRegistrationEmail(String toEmail, String eventTitle) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Registration Confirmation - " + eventTitle);
        message.setText("You have successfully registered for the event: " + eventTitle + "\n\nThank you!");

        mailSender.send(message);
        System.out.println("✅ Email sent to: " + toEmail);
    }
}


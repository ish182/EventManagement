package com.college.eventmanagement.controller;

import com.college.eventmanagement.model.User;
import com.college.eventmanagement.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ===============================
    // LOGIN SECTION
    // ===============================

    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // login.html
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {

        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(password)) {
                session.setAttribute("loggedInUser", user);

                // ✅ Redirect based on role
                if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                    return "redirect:/admin/dashboard";
                } else {
                    return "redirect:/user/dashboard";
                }
            } else {
                model.addAttribute("error", "Incorrect password!");
                return "login";
            }
        } else {
            model.addAttribute("error", "User not found!");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ===============================
    // REGISTRATION SECTION
    // ===============================

    @GetMapping("/signup")
    public String showSignupPage() {
        return "reg"; // reg.html
    }

    @PostMapping("/signup")
    public String registerUser(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String role, // ✅ added role
                               Model model) {

        // Check if email already exists
        if (userRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "Email already registered!");
            return "reg";
        }

        // ✅ Save user with selected role
        User newUser = new User();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setRole(role); // take role from dropdown
        userRepository.save(newUser);

        model.addAttribute("message", "Registration successful! Please log in.");
        return "login";
    }
}

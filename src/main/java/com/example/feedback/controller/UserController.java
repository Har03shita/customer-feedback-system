package com.example.feedback.controller;

import com.example.feedback.entity.Feedback;
import com.example.feedback.entity.User;
import com.example.feedback.repository.FeedbackRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        model.addAttribute("feedbacks", feedbackRepository.findByUser(user));
        model.addAttribute("feedback", new Feedback());

        return "user-dashboard";
    }

    @PostMapping("/save")
    public String saveFeedback(@ModelAttribute Feedback feedback,
                               HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        feedback.setUser(user);
        feedback.setDate(LocalDate.now());

        feedbackRepository.save(feedback);

        return "redirect:/user/dashboard";
    }

    @GetMapping("/edit/{id}")
    public String editFeedback(@PathVariable Long id,
                               Model model,
                               HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        Feedback feedback = feedbackRepository.findById(id).orElse(null);

        if (feedback != null &&
                feedback.getUser().getId().equals(user.getId())) {

            model.addAttribute("feedback", feedback);
            model.addAttribute("feedbacks",
                    feedbackRepository.findByUser(user));

            return "user-dashboard";
        }

        return "redirect:/user/dashboard";
    }
}
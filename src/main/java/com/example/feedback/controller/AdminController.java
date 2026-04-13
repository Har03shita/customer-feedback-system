package com.example.feedback.controller;

import com.example.feedback.entity.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("feedbacks", feedbackRepository.findAll());

        return "admin-dashboard";
    }

    @GetMapping("/view/{id}")
    public String viewFeedback(@PathVariable Long id, Model model) {

        Feedback feedback = feedbackRepository.findById(id).orElse(null);

        model.addAttribute("feedback", feedback);

        return "view-feedback";
    }

    @GetMapping("/edit/{id}")
    public String editFeedback(@PathVariable Long id, Model model) {

        Feedback feedback = feedbackRepository.findById(id).orElse(null);

        model.addAttribute("feedback", feedback);

        return "edit-feedback";
    }

    @PostMapping("/save")
    public String saveUpdatedFeedback(@ModelAttribute Feedback feedback) {

        Feedback existing =
                feedbackRepository.findById(feedback.getId()).orElse(null);

        if (existing != null) {
            existing.setMessage(feedback.getMessage());
            existing.setDate(feedback.getDate());

            feedbackRepository.save(existing);
        }

        return "redirect:/admin/dashboard";
    }

    @GetMapping("/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackRepository.deleteById(id);

        return "redirect:/admin/dashboard";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
}
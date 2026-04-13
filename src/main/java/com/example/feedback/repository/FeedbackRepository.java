package com.example.feedback.repository;

import com.example.feedback.entity.Feedback;
import com.example.feedback.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback,Long> {
    List<Feedback> findByUser(User user);
}

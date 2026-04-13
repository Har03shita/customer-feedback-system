package com.example.feedback.service;

import com.example.feedback.entity.User;
import com.example.feedback.repository.FeedbackRepository;
import com.example.feedback.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public void registerUser(User user) {
        userRepository.save(user);
    }

    public User loginUser(String username, String password){
        User user = userRepository.findByUsername(username);
        if(user!=null && user.getPassword().equals(password)){
            return user;
        }
        return null;
    }
}

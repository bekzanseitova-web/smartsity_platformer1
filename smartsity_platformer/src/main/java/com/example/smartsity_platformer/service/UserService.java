package com.example.smartsity_platformer.service;

import com.example.smartsity_platformer.model.User;
import com.example.smartsity_platformer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public void registerUser(User user) {
        userRepository.save(user);
    }

    public User login(String username, String password) {
        User existing = userRepository.findByUsername(username);
        if (existing != null && existing.getPassword().equals(password)) {
            return existing;
        }
        return null;
    }
}


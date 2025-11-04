package com.example.smartsity_platformer.repository;

import com.example.smartsity_platformer.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}




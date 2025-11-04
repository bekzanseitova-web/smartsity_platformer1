package com.example.smartsity_platformer.repository;

import com.example.smartsity_platformer.model.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitizenRepository extends JpaRepository<Citizen, Long> {
}


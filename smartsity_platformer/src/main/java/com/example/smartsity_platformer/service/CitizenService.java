package com.example.smartsity_platformer.service;

import com.example.smartsity_platformer.model.Citizen;
import com.example.smartsity_platformer.repository.CitizenRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CitizenService {

    private final CitizenRepository citizenRepository;

    public CitizenService(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }

    public List<Citizen> getAll() {
        return citizenRepository.findAll();
    }

    public void addCitizen(Citizen citizen) {
        citizenRepository.save(citizen);
    }

    public void deleteCitizen(Long id) {
        citizenRepository.deleteById(id);
    }
}

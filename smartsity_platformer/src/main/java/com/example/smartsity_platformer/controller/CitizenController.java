package com.example.smartsity_platformer.controller;

import com.example.smartsity_platformer.model.Citizen;
import com.example.smartsity_platformer.service.CitizenService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/citizens")
public class CitizenController {

    private final CitizenService citizenService;

    public CitizenController(CitizenService citizenService) {
        this.citizenService = citizenService;
    }

    @GetMapping
    public String listCitizens(Model model) {
        model.addAttribute("citizens", citizenService.getAll());
        return "citizens";
    }

    @PostMapping("/add")
    public String addCitizen(@ModelAttribute Citizen citizen) {
        citizenService.addCitizen(citizen);
        return "redirect:/citizens";
    }

    @GetMapping("/delete/{id}")
    public String deleteCitizen(@PathVariable Long id) {
        citizenService.deleteCitizen(id);
        return "redirect:/citizens";
    }
}

package com.example.smartsity_platformer.controller;

import com.example.smartsity_platformer.model.Report;
import com.example.smartsity_platformer.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping
    public String listReports(Model model) {
        model.addAttribute("reports", reportService.getAll());
        return "reports";
    }

    @PostMapping("/add")
    public String addReport(@RequestParam String title,
                            @RequestParam String description,
                            @RequestParam String level) {
        Report report = new Report();
        report.setTitle(title);
        report.setDescription(description);
        report.setLevel(level);
        reportService.save(report);
        return "redirect:/reports";
    }

    @GetMapping("/delete/{id}")
    public String deleteReport(@PathVariable Long id) {
        reportService.delete(id);
        return "redirect:/reports";
    }
}



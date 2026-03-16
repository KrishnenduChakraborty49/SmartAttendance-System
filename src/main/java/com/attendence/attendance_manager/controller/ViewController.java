package com.attendence.attendance_manager.controller;
import org.springframework.ui.Model;
import com.attendence.attendance_manager.repository.AttendanceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {
    private final AttendanceRepository repository;

    public ViewController(AttendanceRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        // This sends the list of attendance from DB to the HTML
        model.addAttribute("records", repository.findAll());
        return "index"; // Looks for src/main/resources/templates/index.html
    }
}

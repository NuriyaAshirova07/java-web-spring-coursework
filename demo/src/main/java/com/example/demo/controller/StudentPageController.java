// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.controller;

import com.example.demo.student.StudentService;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Hidden
@Controller
public class StudentPageController {
    private final StudentService service;

    public StudentPageController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", service.findAll());
        return "students";
    }
}
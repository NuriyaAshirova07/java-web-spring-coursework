// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Hidden
@Controller
public class WebController {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    @GetMapping("/home")
    public String home(@RequestParam(name = "name", defaultValue = "Qonaq") String name, Model model) {
        model.addAttribute("name", name);
        model.addAttribute("time", LocalDateTime.now().format(FORMAT));
        model.addAttribute("items", List.of("Spring Boot", "Thymeleaf", "Swagger"));
        return "home";
    }
}
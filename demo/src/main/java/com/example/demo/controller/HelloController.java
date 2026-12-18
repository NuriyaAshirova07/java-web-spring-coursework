// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/hello")
@Tag(name = "Hello", description = "Greeting endpoints")
public class HelloController {
    @GetMapping
    @Operation(summary = "Say hello", description = "Returns a greeting for the given name.")
    public Map<String, String> hello(@RequestParam(name = "name", defaultValue = "World") String name) {
        return Map.of("message", "Hello, " + name + "!");
    }

    @GetMapping("/second")
    @Operation(summary = "Welcome back", description = "Returns a welcome-back message for the given name.")
    public Map<String, String> hello2(@RequestParam(name = "name", defaultValue = "World") String name) {
        return Map.of("message", "Welcome back, " + name + "!");
    }
}
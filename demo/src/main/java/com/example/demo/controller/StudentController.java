// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.controller;

import com.example.demo.student.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Students", description = "Student management")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List students")
    public List<StudentResponse> list() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student")
    public StudentResponse get(@PathVariable("id") Long id) { return service.find(id); }

    @PostMapping
    @Operation(summary = "Create a student")
    public ResponseEntity<StudentResponse> create(@RequestBody StudentRequest request) {
        StudentResponse student = service.create(request);
        return ResponseEntity.created(URI.create("/api/students/" + student.id())).body(student);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a student")
    public StudentResponse update(@PathVariable("id") Long id, @RequestBody StudentRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
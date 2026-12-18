// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.student;

public record StudentResponse(Long id, String name, String email) {
    public static StudentResponse from(Student student) {
        return new StudentResponse(student.getId(), student.getName(), student.getEmail());
    }
}
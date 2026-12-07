package com.lab.course;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
@RestController
@RequestMapping("/api/enrollments")
public class CourseApplication {

    static class Enrollment {

    public Integer id;
    public String studentName;
    public String courseName;
    public String email;

    // No-argument constructor
    public Enrollment() {
    }

    // Parameterized constructor
    public Enrollment(Integer id, String studentName,
                      String courseName, String email) {
        this.id = id;
        this.studentName = studentName;
        this.courseName = courseName;
        this.email = email;
    }
}

    // Temporary storage
    private List<Enrollment> enrollments = new ArrayList<>();

    private int nextId = 1;

    public static void main(String[] args) {
        SpringApplication.run(CourseApplication.class, args);
    }

    // CREATE - Add enrollment
    @PostMapping
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment) {

        enrollment.id = nextId++;

        enrollments.add(enrollment);

        return enrollment;
    }

    // READ - Get all enrollments
    @GetMapping
    public List<Enrollment> getAllEnrollments() {

        return enrollments;
    }

    // READ - Get enrollment by ID
    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable int id) {

        return enrollments.stream()
                .filter(e -> e.id == id)
                .findFirst()
                .orElse(null);
    }

    // UPDATE - Update enrollment
    @PutMapping("/{id}")
    public Enrollment updateEnrollment(
            @PathVariable int id,
            @RequestBody Enrollment updatedEnrollment) {

        for (Enrollment e : enrollments) {

            if (e.id == id) {

                e.studentName = updatedEnrollment.studentName;
                e.courseName = updatedEnrollment.courseName;
                e.email = updatedEnrollment.email;

                return e;
            }
        }

        return null;
    }

    // DELETE - Delete enrollment
    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable int id) {

        boolean removed = enrollments.removeIf(e -> e.id == id);

        if (removed) {
            return "Enrollment deleted successfully!";
        }

        return "Enrollment not found!";
    }
}

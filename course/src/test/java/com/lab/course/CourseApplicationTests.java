package com.lab.course;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CourseApplicationTests {

    private CourseApplication app;

    @BeforeEach
    void setUp() {
        app = new CourseApplication();
    }

    // CREATE - Test adding enrollment
    @Test
    void testCreateEnrollment() {

        CourseApplication.Enrollment enrollment =
                new CourseApplication.Enrollment(
                        null,
                        "Asra",
                        "Software Engineering",
                        "asra@gmail.com"
                );

        CourseApplication.Enrollment result =
                app.createEnrollment(enrollment);

        assertEquals(1, result.id);
        assertEquals("Asra", result.studentName);
        assertEquals("Software Engineering", result.courseName);
        assertEquals("asra@gmail.com", result.email);
    }

    // READ - Test getting all enrollments
    @Test
    void testGetAllEnrollments() {

        CourseApplication.Enrollment enrollment =
                new CourseApplication.Enrollment(
                        null, "Asra", "Software Engineering",
                        "asra@gmail.com"
                );

        app.createEnrollment(enrollment);

        List<CourseApplication.Enrollment> result =
                app.getAllEnrollments();

        assertEquals(1, result.size());
        assertEquals("Asra", result.get(0).studentName);
    }

    // READ - Test getting enrollment by existing ID
    @Test
    void testGetEnrollmentById() {

        CourseApplication.Enrollment enrollment =
                new CourseApplication.Enrollment(
                        null, "Asra", "Software Engineering",
                        "asra@gmail.com"
                );

        app.createEnrollment(enrollment);

        CourseApplication.Enrollment result =
                app.getEnrollmentById(1);

        assertNotNull(result);
        assertEquals("Asra", result.studentName);
    }

    // READ - Test getting enrollment with non-existing ID
    @Test
    void testGetEnrollmentByInvalidId() {

        CourseApplication.Enrollment result =
                app.getEnrollmentById(99);

        assertNull(result);
    }

    // UPDATE - Test updating existing enrollment
    @Test
    void testUpdateEnrollment() {

        CourseApplication.Enrollment enrollment =
                new CourseApplication.Enrollment(
                        null, "Asra", "Software Engineering",
                        "asra@gmail.com"
                );

        app.createEnrollment(enrollment);

        CourseApplication.Enrollment updated =
                new CourseApplication.Enrollment(
                        null, "Ameer", "Computer Science",
                        "ameer@gmail.com"
                );

        CourseApplication.Enrollment result =
                app.updateEnrollment(1, updated);

        assertNotNull(result);
        assertEquals("Ameer", result.studentName);
        assertEquals("Computer Science", result.courseName);
        assertEquals("ameer@gmail.com", result.email);
    }

    // UPDATE - Test updating non-existing enrollment
    @Test
    void testUpdateInvalidEnrollment() {

        CourseApplication.Enrollment updated =
                new CourseApplication.Enrollment(
                        null, "Ameer", "Computer Science",
                        "ameer@gmail.com"
                );

        CourseApplication.Enrollment result =
                app.updateEnrollment(99, updated);

        assertNull(result);
    }

    // DELETE - Test deleting existing enrollment
    @Test
    void testDeleteEnrollment() {

        CourseApplication.Enrollment enrollment =
                new CourseApplication.Enrollment(
                        null, "Asra", "Software Engineering",
                        "asra@gmail.com"
                );

        app.createEnrollment(enrollment);

        String result = app.deleteEnrollment(1);

        assertEquals("Enrollment deleted successfully!", result);
        assertEquals(0, app.getAllEnrollments().size());
    }

    // DELETE - Test deleting non-existing enrollment
    @Test
    void testDeleteInvalidEnrollment() {

        String result = app.deleteEnrollment(99);

        assertEquals("Enrollment not found!", result);
    }

    // Test no-argument constructor
    @Test
    void testEnrollmentNoArgumentConstructor() {

        CourseApplication.Enrollment enrollment =
                new CourseApplication.Enrollment();

        assertNull(enrollment.id);
        assertNull(enrollment.studentName);
        assertNull(enrollment.courseName);
        assertNull(enrollment.email);
    }
}


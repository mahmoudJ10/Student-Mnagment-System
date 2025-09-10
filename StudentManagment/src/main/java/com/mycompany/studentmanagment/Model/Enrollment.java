package com.mycompany.studentmanagment.model;

import java.time.LocalDate;

public class Enrollment {
    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private String semester;

    public Enrollment(Student student, Course course, LocalDate enrollmentDate, String semester) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
        this.semester = semester;
    }

    // Getters
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public String getSemester() { return semester; }

    @Override
    public String toString() {
        return String.format("Student: %s | Course: %s | Date: %s | Semester: %s",
                student.getName(), course.getName(), enrollmentDate, semester);
    }
}
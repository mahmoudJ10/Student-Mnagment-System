package com.mycompany.studentmanagment.model;

public class Student extends Person {
    private String major;
    private int enrollmentYear;

    public Student(int id, String name, String email, int age, String major, int enrollmentYear) {
        super(id, name, email, age);
        this.major = major;
        this.enrollmentYear = enrollmentYear;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    // Getters and Setters
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) { this.enrollmentYear = enrollmentYear; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Email: %-20s | Age: %2d | Major: %-10s | Year: %d",
                id, name, email, age, major, enrollmentYear);
    }
}
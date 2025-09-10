package com.mycompany.studentmanagment.Factory;

import com.mycompany.studentmanagment.model.Student;

public class StudentFactory {
    public static Student createStudent(String name, String email, int age, String major, int enrollmentYear) {
        // In a real application, we might generate ID from database
        return new Student(0, name, email, age, major, enrollmentYear);
    }
    
    public static Student createStudentWithId(int id, String name, String email, int age, String major, int enrollmentYear) {
        return new Student(id, name, email, age, major, enrollmentYear);
    }
}
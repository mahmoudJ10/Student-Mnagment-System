
package com.mycompany.studentmanagment;

import com.mycompany.studentmanagment.Exception.*;
import com.mycompany.studentmanagment.model.*;
import com.mycompany.studentmanagment.service.*;
import com.mycompany.studentmanagment.Strategy.*;
import com.mycompany.studentmanagment.observer.*;
import com.mycompany.studentmanagment.util.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StudentManagement {
    private StudentService studentService;
    private CourseService courseService;
    private SearchStrategy searchStrategy;
    private EnrollmentObserver enrollmentObserver;
    private Scanner scanner;



    public StudentManagement() {
        this.studentService = new StudentService();
        this.courseService = new CourseService();
        this.enrollmentObserver = new EmailNotificationService();
        this.scanner = new Scanner(System.in);
        
        // Initialize with some sample data
        initializeSampleData();
    }

    public void initializeSampleData() {
        try {
            // Add sample students
            studentService.add(new Student(1, "John Doe", "john@email.com", 20, "Computer Science", 2022));
            studentService.add(new Student(2, "Jane Smith", "jane@email.com", 21, "Mathematics", 2021));
            studentService.add(new Student(3, "Bob Johnson", "bob@email.com", 19, "Computer Science", 2023));
            
            // Add sample courses
            courseService.add(new Course("CS101", "Introduction to Programming", 3, "Dr. Smith"));
            courseService.add(new Course("MATH201", "Calculus I", 4, "Prof. Johnson"));
            courseService.add(new Course("CS202", "Data Structures", 3, "Dr. Williams"));
        } catch (Exception e) {
            System.out.println("Error initializing sample data: " + e.getMessage());
        }
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Students");
            System.out.println("6. View Courses");
            System.out.println("7. Enroll Student in Course");
            System.out.println("8. View Student Statistics");
            System.out.println("9. Exit");
            System.out.print("Choose an option (1-9): ");

            int choice = getIntInput();

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> updateStudent();
                    case 4 -> deleteStudent();
                    case 5 -> searchStudents();
                    case 6 -> viewCourses();
                    case 7 -> enrollStudent();
                    case 8 -> showStatistics();
                    case 9 -> {
                        System.out.println("Thank you for using Student Management System!");
                        return;
                    }
                    default -> System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addStudent() throws InvalidDataException, DuplicateEntryException {
        System.out.println("\n--- Add New Student ---");
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        if (!Validator.isValidEmail(email)) {
            throw new InvalidDataException("Invalid email format");
        }
        
        System.out.print("Enter Age: ");
        int age = getIntInput();
        if (!Validator.isValidAge(age)) {
            throw new InvalidDataException("Age must be between 16 and 100");
        }
        
        System.out.print("Enter Major: ");
        String major = scanner.nextLine();
        
        System.out.print("Enter Enrollment Year: ");
        int year = getIntInput();
        if (!Validator.isValidYear(year)) {
            throw new InvalidDataException("Invalid enrollment year");
        }

        Student student = new Student(0, name, email, age, major, year);
        studentService.add(student);
        
        System.out.println("Student added successfully with ID: " + student.getId());
    }

    public void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAll();
        
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        
        System.out.println("Total Students: " + students.size());
        System.out.println("-".repeat(80));
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void updateStudent() throws StudentNotFoundException, InvalidDataException {
        System.out.println("\n--- Update Student ---");
        List<Student> students = studentService.getAll();
        
        if (students.isEmpty()) {
            System.out.println("No students to update!");
            return;
        }

        System.out.print("Enter Student ID to update: ");
        int id = getIntInput();
        
        Student existingStudent = studentService.getById(id);
        System.out.println("Current details: " + existingStudent);
        
        System.out.print("Enter new Name (" + existingStudent.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) existingStudent.setName(name);

        System.out.print("Enter new Email (" + existingStudent.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.trim().isEmpty()) {
            if (!Validator.isValidEmail(email)) {
                throw new InvalidDataException("Invalid email format");
            }
            existingStudent.setEmail(email);
        }

        System.out.print("Enter new Age (" + existingStudent.getAge() + "): ");
        String ageInput = scanner.nextLine();
        if (!ageInput.trim().isEmpty()) {
            int age = Integer.parseInt(ageInput);
            if (!Validator.isValidAge(age)) {
                throw new InvalidDataException("Age must be between 16 and 100");
            }
            existingStudent.setAge(age);
        }

        System.out.print("Enter new Major (" + existingStudent.getMajor() + "): ");
        String major = scanner.nextLine();
        if (!major.trim().isEmpty()) existingStudent.setMajor(major);

        System.out.print("Enter new Enrollment Year (" + existingStudent.getEnrollmentYear() + "): ");
        String yearInput = scanner.nextLine();
        if (!yearInput.trim().isEmpty()) {
            int year = Integer.parseInt(yearInput);
            if (!Validator.isValidYear(year)) {
                throw new InvalidDataException("Invalid enrollment year");
            }
            existingStudent.setEnrollmentYear(year);
        }

        studentService.update(existingStudent);
        System.out.println("Student updated successfully!");
    }

    private void deleteStudent() throws StudentNotFoundException {
        System.out.println("\n--- Delete Student ---");
        List<Student> students = studentService.getAll();
        
        if (students.isEmpty()) {
            System.out.println("No students to delete!");
            return;
        }

        System.out.print("Enter Student ID to delete: ");
        int id = getIntInput();
        
        Student student = studentService.getById(id);
        System.out.println("About to delete: " + student);
        System.out.print("Are you sure? (y/n): ");
        
        String confirmation = scanner.nextLine();
        if (confirmation.equalsIgnoreCase("y")) {
            studentService.delete(id);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void searchStudents() {
        System.out.println("\n--- Search Students ---");
        System.out.println("1. Search by Name");
        System.out.println("2. Search by Major");
        System.out.print("Choose search option (1-2): ");
        
        int choice = getIntInput();
        List<Student> students = studentService.getAll();
        List<Student> results;

        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        // Strategy pattern in action
        switch (choice) {
            case 1:{ 
                   searchStrategy = new SearchByNameStrategy();
                      break;
                   }
            
            case 2 : {searchStrategy = new SearchByCourseStrategy();
                      break;
                     }
            default : {
                System.out.println("Invalid choice!");
                return;
            }
        }

        results = searchStrategy.search(keyword, students);

        if (results.isEmpty()) {
            System.out.println("No students found!");
        } else {
            System.out.println("Search Results (" + results.size() + " found):");
            System.out.println("-".repeat(80));
            for (Student student : results) {
                System.out.println(student);
            }
        }
    }

    private void viewCourses() {
        System.out.println("\n--- Available Courses ---");
        List<Course> courses = courseService.getAll();
        
        if (courses.isEmpty()) {
            System.out.println("No courses found!");
            return;
        }
        
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private void enrollStudent() throws StudentNotFoundException {
        System.out.println("\n--- Enroll Student in Course ---");
        
        System.out.print("Enter Student ID: ");
        int studentId = getIntInput();
        Student student = studentService.getById(studentId);
        
        System.out.print("Enter Course Code: ");
        
        String courseCode = scanner.nextLine();
        Course course = null;
        try {
            course = courseService.getByCode(courseCode);
        } catch (CourseNotFoundException ex) {
            Logger.getLogger(StudentManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        if (course == null) {
            System.out.println("Course not found!");
            return;
        }
        
        System.out.print("Enter Semester: ");
        String semester = scanner.nextLine();
        
        Enrollment enrollment = new Enrollment(student, course, LocalDate.now(), semester);
        
        // Observer pattern in action
        enrollmentObserver.onEnrollment(student, course);
        
        System.out.println("Student enrolled successfully!");
    }

    private void showStatistics() {
        System.out.println("\n--- Statistics ---");
        List<Student> students = studentService.getAll();
        
        if (students.isEmpty()) {
            System.out.println("No students available for statistics!");
            return;
        }

        int totalStudents = students.size();
        double averageAge = students.stream().mapToInt(Student::getAge).average().orElse(0);
        
        long csStudents = students.stream().filter(s -> s.getMajor().equalsIgnoreCase("Computer Science")).count();
        long mathStudents = students.stream().filter(s -> s.getMajor().equalsIgnoreCase("Mathematics")).count();
        long otherStudents = totalStudents - csStudents - mathStudents;

        System.out.println("Total Students: " + totalStudents);
        System.out.printf("Average Age: %.1f years\n", averageAge);
        System.out.println("Computer Science Students: " + csStudents);
        System.out.println("Mathematics Students: " + mathStudents);
        System.out.println("Other Majors: " + otherStudents);
    }

    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
    
       
    public static void main(String[] args) throws InvalidDataException, DuplicateEntryException {
      StudentManagement student = new StudentManagement();
    
      student.addStudent();
      
     student.searchStudents();
      
    }

}
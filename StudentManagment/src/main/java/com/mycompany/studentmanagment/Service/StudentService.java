package com.mycompany.studentmanagment.service;

 import com.mycompany.studentmanagment.model.Student;
import com.mycompany.studentmanagment.Exception.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService implements DataService<Student> {
    private List<Student> students;
    private int nextId;

    public StudentService() {
        this.students = new ArrayList<>();
        this.nextId = 1;
    }

    @Override
    public void add(Student student) throws DuplicateEntryException {
        // Check for duplicate email
        for (Student s : students) {
            if (s.getEmail().equalsIgnoreCase(student.getEmail())) {
                throw new DuplicateEntryException("Student with email " + student.getEmail() + " already exists");
            }
        }
        
        student.setId(nextId++);
        students.add(student);
    }

    @Override
    public void update(Student updatedStudent) throws StudentNotFoundException {
        Student student = getById(updatedStudent.getId());
        if (student != null) {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setAge(updatedStudent.getAge());
            student.setMajor(updatedStudent.getMajor());
            student.setEnrollmentYear(updatedStudent.getEnrollmentYear());
        } else {
            throw new StudentNotFoundException("Student with ID " + updatedStudent.getId() + " not found");
        }
    }

    @Override
    public void delete(int id) throws StudentNotFoundException {
        Student student = getById(id);
        if (student != null) {
            students.remove(student);
        } else {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }
    }

    @Override
    public Student getById(int id) throws StudentNotFoundException {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found"));
    }

    @Override
    public List<Student> getAll() {
        return new ArrayList<>(students);
    }

    public List<Student> getStudentsByMajor(String major) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getMajor().equalsIgnoreCase(major)) {
                result.add(student);
            }
        }
        return result;
    }
}
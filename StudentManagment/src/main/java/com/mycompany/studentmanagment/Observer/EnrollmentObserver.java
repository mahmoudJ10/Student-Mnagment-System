package com.mycompany.studentmanagment.observer;


 import com.mycompany.studentmanagment.model.Student;
 import com.mycompany.studentmanagment.model.Course;


public interface EnrollmentObserver {
    void onEnrollment(Student student, Course course);
}

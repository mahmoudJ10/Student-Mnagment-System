
package com.mycompany.studentmanagment.observer;

import com.mycompany.studentmanagment.model.Student;
import com.mycompany.studentmanagment.model.Course;

public class EmailNotificationService implements EnrollmentObserver {
    @Override
    public void onEnrollment(Student student, Course course) {
        System.out.println("Sending email to " + student.getEmail() + 
                          ": You have been enrolled in " + course.getName());
        // In a real application, this would send an actual email
    }
}
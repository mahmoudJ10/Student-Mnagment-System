package  com.mycompany.studentmanagment.service;

import com.mycompany.studentmanagment.model.Course;
import com.mycompany.studentmanagment.Exception.*;
import java.util.ArrayList;
import java.util.List;
import com.mycompany.studentmanagment.util.Validator;

public class CourseService extends Validator implements DataService<Course>  {
    private List<Course> courses;
    
    public CourseService() {
        this.courses = new ArrayList<>();
    }

    @Override
    public void add(Course course) throws DuplicateEntryException {
    
    for(Course c : courses){
        
        
        if(c.getCode().equals(course.getCode())){
          throw new DuplicateEntryException("Course with "+course.getCode()+" alredy Exisit !");
         }
        else if(Validator.isValidCourseCode(c.getCode())){
           throw new Error(" couese's Code Length must be at least "+Validator.getRequiredCourseLen());
        }
        
      }
    }

    @Override
    public void update(Course updatedCourse) throws CourseNotFoundException {
        Course course = getByCode(updatedCourse.getCode());
        if (course != null) {
            course.setName(updatedCourse.getName());
            course.setCredits(updatedCourse.getCredits());
            course.setInstructor(updatedCourse.getInstructor());
        } else {
            throw new CourseNotFoundException("Course with code " + updatedCourse.getCode() + " not found");
        }
    }

    @Override
    public void delete(int id) throws CourseNotFoundException {
        // This method doesn't make sense for courses identified by code
        throw new UnsupportedOperationException("Use deleteByCode method instead");
    }

    public void deleteByCode(String code) throws CourseNotFoundException {
        Course course = getByCode(code);
        if (course != null) {
            courses.remove(course);
        } else {
            throw new CourseNotFoundException("Course with code " + code + " not found");
        }
    }

    @Override
    public Course getById(int id) throws CourseNotFoundException {
        // This method doesn't make sense for courses identified by code
        throw new UnsupportedOperationException("Use getByCode method instead");
    }

    public Course getByCode(String code) throws CourseNotFoundException {
        return courses.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException("Course with code " + code + " not found"));
    }

    @Override
    public List<Course> getAll() {
        return new ArrayList<>(courses);
    }

    public List<Course> getCoursesByInstructor(String instructor) {
        List<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getInstructor().equalsIgnoreCase(instructor)) {
                result.add(course);
            }
        }
        return result;
    }

    public List<Course> getCoursesByCredits(int minCredits, int maxCredits) {
        List<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getCredits() >= minCredits && course.getCredits() <= maxCredits) {
                result.add(course);
            }
        }
        return result;
    }
}
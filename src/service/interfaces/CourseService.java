package service.interfaces;

import model.Course;

import java.util.List;

public interface CourseService {
    void createCourse(Course course);
    List<Course> getCoursesSortedByCreditsDesc();
    void updateCourse(int id, Course course);
    void deleteCourse(int id);
}
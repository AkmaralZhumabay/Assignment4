package service;

import exception.InvalidInputException;
import exception.ResourceNotFoundException;
import model.Course;
import repository.interfaces.CourseRepository;
import service.interfaces.CourseService;
import utils.SortingUtils;

import java.util.List;

public class CourseServiceImpl implements CourseService {

    private final CourseRepository repo;

    public CourseServiceImpl(CourseRepository repo) {
        this.repo = repo;
    }

    private void validate(Course c) {
        if (c.getName() == null || c.getName().trim().isEmpty()) {
            throw new InvalidInputException("Course name cannot be empty");
        }
        if (c.getCredits() <= 0) {
            throw new InvalidInputException("Credits must be > 0");
        }
    }

    @Override
    public void createCourse(Course course) {
        validate(course);
        repo.create(course);
    }

    @Override
    public List<Course> getCoursesSortedByCreditsDesc() {
        List<Course> courses = repo.getAll();

//Lambda sorting, credits DESC
        SortingUtils.sortBy(courses, (a, b) -> Integer.compare(b.getCredits(), a.getCredits()));

        return courses;
    }

    @Override
    public void updateCourse(int id, Course course) {
        validate(course);
        if (repo.getById(id) == null) {
            throw new ResourceNotFoundException("Course not found: id=" + id);
        }
        int rows = repo.update(id, course);
        if (rows == 0) {
            throw new ResourceNotFoundException("Course not found: id=" + id);
        }
    }

    @Override
    public void deleteCourse(int id) {
        if (repo.getById(id) == null) {
            throw new ResourceNotFoundException("Course not found: id=" + id);
        }
        int rows = repo.delete(id);
        if (rows == 0) {
            throw new ResourceNotFoundException("Course not found: id=" + id);
        }
    }
}
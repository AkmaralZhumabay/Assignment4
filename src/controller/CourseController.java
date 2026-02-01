package controller;

import interfaces.Printable;
import model.Course;
import service.interfaces.CourseService;

public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    public void create(Course c) {
        service.createCourse(c);
    }

    public void listSortedByCreditsDesc() {
        Printable.printHeader("COURSES(sorted by credits desc)");
        for (Course c : service.getCoursesSortedByCreditsDesc()) {
            c.print();
        }
    }

    public void update(int id, Course c) {
        service.updateCourse(id, c);
    }

    public void delete(int id) {
        service.deleteCourse(id);
    }
}
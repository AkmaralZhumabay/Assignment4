package controller;

import interfaces.Printable;
import service.interfaces.EnrollmentService;

public class EnrollmentController {
    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    public void enroll(int studentId, int courseId) {
        service.enroll(studentId, courseId);
        Printable.printHeader("ENROLLMENT");
        System.out.println("Enrolled student " + studentId + " into course " + courseId);
    }

    public void remove(int studentId, int courseId) {
        service.removeEnrollment(studentId, courseId);
        Printable.printHeader("ENROLLMENT REMOVED");
        System.out.println("Removed enrollment student " + studentId + " from course " + courseId);
    }
}
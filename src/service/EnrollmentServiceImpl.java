package service;

import exception.DuplicateResourceException;
import exception.ResourceNotFoundException;
import model.Enrollment;
import repository.interfaces.EnrollmentRepository;
import service.interfaces.EnrollmentService;

public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository repo;

    public EnrollmentServiceImpl(EnrollmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public void enroll(int studentId, int courseId) {
        if (!repo.studentExists(studentId)) {
            throw new ResourceNotFoundException("Student not found: id=" + studentId);
        }
        if (!repo.courseExists(courseId)) {
            throw new ResourceNotFoundException("Course not found: id=" + courseId);
        }
        if (repo.enrollmentExists(studentId, courseId)) {
            throw new DuplicateResourceException("Student already enrolled in this course");
        }
        repo.create(new Enrollment(0, studentId, courseId));
    }

    @Override
    public void removeEnrollment(int studentId, int courseId) {
        int rows = repo.deleteByStudentAndCourse(studentId, courseId);
        if (rows == 0) {
            throw new ResourceNotFoundException("Enrollment not found for studentId=" + studentId + " courseId=" + courseId);
        }
    }
}
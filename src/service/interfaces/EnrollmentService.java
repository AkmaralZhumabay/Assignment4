package service.interfaces;

public interface EnrollmentService {
    void enroll(int studentId, int courseId);
    void removeEnrollment(int studentId, int courseId);
}
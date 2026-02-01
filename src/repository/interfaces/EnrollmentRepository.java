package repository.interfaces;

import model.Enrollment;

public interface EnrollmentRepository extends CrudRepository<Enrollment> {
    boolean studentExists(int studentId);
    boolean courseExists(int courseId);
    boolean enrollmentExists(int studentId, int courseId);
    int deleteByStudentAndCourse(int studentId, int courseId);
}
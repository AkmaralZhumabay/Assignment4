package repository.interfaces;

import dto.StudentCreditSummary;
import model.Student;

public interface StudentRepository extends CrudRepository<Student> {
    StudentCreditSummary getStudentWithMostCredits();
    boolean emailExists(String email);
}
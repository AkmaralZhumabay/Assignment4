package service.interfaces;

import dto.StudentCreditSummary;
import model.Student;

import java.util.List;

public interface StudentService {
    void createStudent(Student student);
    List<Student> getStudentsSortedByName();
    void updateStudent(int id, Student student);
    void deleteStudent(int id);
    StudentCreditSummary getTopStudentByCredits();
}
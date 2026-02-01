package controller;

import dto.StudentCreditSummary;
import interfaces.Printable;
import model.Student;
import service.interfaces.StudentService;

public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    public void create(Student s) {
        service.createStudent(s);
    }

    public void listSortedByName() {
        Printable.printHeader("STUDENTS(sorted by name)" );
        for (Student s : service.getStudentsSortedByName()) {
            s.print();
        }
    }

    public void update(int id, Student s) {
        service.updateStudent(id, s);
    }

    public void delete(int id) {
        service.deleteStudent(id);
    }

    public void showTopByCredits() {
        Printable.printHeader("TOP STUDENT BY TOTAL CREDITS");
        StudentCreditSummary top = service.getTopStudentByCredits();
        System.out.println(top == null ? "No data" : top);
    }
}
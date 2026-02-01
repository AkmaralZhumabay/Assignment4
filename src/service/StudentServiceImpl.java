package service;

import dto.StudentCreditSummary;
import exception.DatabaseOperationException;
import exception.DuplicateResourceException;
import exception.InvalidInputException;
import exception.ResourceNotFoundException;
import interfaces.Validatable;
import model.Student;
import repository.interfaces.StudentRepository;
import service.interfaces.StudentService;
import utils.SortingUtils;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;
    private final Validatable<Student> validator;

    //DIP, inject interfaces
    public StudentServiceImpl(StudentRepository repo, Validatable<Student> validator) {
        this.repo = repo;
        this.validator = validator;
    }

    @Override
    public void createStudent(Student student) {
        try {
            validator.validate(student);

//business rule, unique email
            if (repo.emailExists(student.getEmail())) {
                throw new DuplicateResourceException("Student with this email already exists");
            }
            repo.create(student);

        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        } catch (RuntimeException e) {
// repo throws DatabaseOperationException (runtime)
            if (e instanceof InvalidInputException || e instanceof DuplicateResourceException) {
                throw e;
            }
            throw new DatabaseOperationException(e.getMessage());
        }
    }

    @Override
    public List<Student> getStudentsSortedByName() {
        List<Student> students = repo.getAll();

//Lambdas requirement: sorting with Comparator lambda
        SortingUtils.sortBy(students, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));

        return students;
    }

    @Override
    public void updateStudent(int id, Student student) {
        try {
            validator.validate(student);

            if (repo.getById(id) == null) {
                throw new ResourceNotFoundException("Student not found: id=" + id);
            }

//If changing email, ensure it is still unique
            Student existing = repo.getById(id);
            if (existing != null && !existing.getEmail().equalsIgnoreCase(student.getEmail())) {
                if (repo.emailExists(student.getEmail())) {
                    throw new DuplicateResourceException("Student with this email already exists");
                }
            }

            int rows = repo.update(id, student);
            if (rows == 0) {
                throw new ResourceNotFoundException("Student not found: id=" + id);
            }

        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    @Override
    public void deleteStudent(int id) {
        if (repo.getById(id) == null) {
            throw new ResourceNotFoundException("Student not found: id=" + id);
        }
        int rows = repo.delete(id);
        if (rows == 0) {
            throw new ResourceNotFoundException("Student not found: id=" + id);
        }
    }

    @Override
    public StudentCreditSummary getTopStudentByCredits() {
        return repo.getStudentWithMostCredits();
    }
}
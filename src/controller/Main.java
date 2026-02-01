package controller;

import exception.DuplicateResourceException;
import exception.InvalidInputException;
import exception.ResourceNotFoundException;
import interfaces.Printable;
import model.Address;
import model.Course;
import model.Student;
import repository.CourseRepositoryJdbc;
import repository.EnrollmentRepositoryJdbc;
import repository.StudentRepositoryJdbc;
import repository.interfaces.CourseRepository;
import repository.interfaces.EnrollmentRepository;
import repository.interfaces.StudentRepository;
import service.CourseServiceImpl;
import service.EnrollmentServiceImpl;
import service.StudentServiceImpl;
import service.interfaces.CourseService;
import service.interfaces.EnrollmentService;
import service.interfaces.StudentService;
import utils.ReflectionUtils;
import utils.StudentValidator;

public class Main {

    public static void main(String[] args) {

        //Repositories(interfaces)
        StudentRepository studentRepo = new StudentRepositoryJdbc();
        CourseRepository courseRepo = new CourseRepositoryJdbc();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepositoryJdbc();

        //Services (interfaces)
        StudentService studentService = new StudentServiceImpl(studentRepo, new StudentValidator());
        CourseService courseService = new CourseServiceImpl(courseRepo);
        EnrollmentService enrollmentService = new EnrollmentServiceImpl(enrollmentRepo);

        //controllers
        StudentController studentController = new StudentController(studentService);
        CourseController courseController = new CourseController(courseService);
        EnrollmentController enrollmentController = new EnrollmentController(enrollmentService);



        //CREATE students
        Printable.printHeader("CREATE STUDENTS");
        safeRun(() -> studentController.create(
                new Student(0, "Aru", "aru@mail.com", new Address("Qyzylorda", "Al-Farabi st 9"))
        ));
        safeRun(() -> studentController.create(
                new Student(0, "Ali", "ali@mail.com", new Address("Qyzylorda", "Zhanqozha Batyr st 3"))
        ));

        //CREATE courses
        Printable.printHeader("CREATE COURSES");
        safeRun(() -> courseController.create(new Course(0, "Databases", 5)));
        safeRun(() -> courseController.create(new Course(0, "OOP", 4)));

        //READ lists, sorted using lambdas inside services
        Printable.printHeader("READ(SORTED LISTS)");
        safeRun(studentController::listSortedByName);
        safeRun(courseController::listSortedByCreditsDesc);

        //UPDATE student + course
        Printable.printHeader("UPDATE STUDENT id=1");
        safeRun(() -> studentController.update(1,
                new Student(1, "Aru Updated", "aru@mail.com", new Address("Qyzylorda", "New Address 1"))
        ));

        Printable.printHeader("UPDATE COURSE id=2");
        safeRun(() -> courseController.update(2, new Course(2, "OOP Advanced", 6)));

        //ENROLLMENTS + Top student by credits
        Printable.printHeader("ENROLLMENTS");
        safeRun(() -> enrollmentController.enroll(1, 1));
        safeRun(() -> enrollmentController.enroll(1, 2));

        Printable.printHeader("TOP STUDENT BY TOTAL CREDITS");
        safeRun(studentController::showTopByCredits);

        //REFLECTION/RTTI
        Printable.printHeader("REFLECTION OUTPUT");
        safeRun(() -> ReflectionUtils.printClassInfo(new Student(0, "Test", "test@mail.com", null)));

        //Trigger exceptions
        Printable.printHeader("VALIDATION ERROR");
        safeRun(() -> studentController.create(new Student(0, "", "bad@mail.com", null)));

        Printable.printHeader("DUPLICATE EMAIL");
        safeRun(() -> studentController.create(new Student(0, "Someone", "aru@mail.com", null)));

        Printable.printHeader("DUPLICATE ENROLLMENT");
        safeRun(() -> enrollmentController.enroll(1, 2));

        //DELETE demo
        Printable.printHeader("REMOVE ENROLLMENT(student 1, course 2)");
        safeRun(() -> enrollmentController.remove(1, 2));

        Printable.printHeader("DELETE STUDENT id=2");
        safeRun(() -> studentController.delete(2));

        Printable.printHeader("DONE");
        System.out.println("All steps executed. Expected errors were printed, program kept running.");
    }

    //Keeps demo running even if error happens
    private static void safeRun(Runnable action) {
        try {
            action.run();
            System.out.println("OK");
        }
        catch (DuplicateResourceException e) {
            System.out.println("DuplicateResourceException: " + e.getMessage());
        }
        catch (InvalidInputException e) {
            System.out.println("InvalidInputException: " + e.getMessage());
        }
        catch (ResourceNotFoundException e) {
            System.out.println("ResourceNotFoundException: " + e.getMessage());
        }
        catch (RuntimeException e) {
            System.out.println("RuntimeException: " + e.getMessage());
        }
    }
}

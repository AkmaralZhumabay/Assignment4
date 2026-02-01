package utils;

import exception.InvalidInputException;
import interfaces.Validatable;
import model.Student;

public class StudentValidator implements Validatable<Student> {

    @Override
    public void validate(Student s) {
        requireNotBlank(s.getName(), "Student name");
        requireNotBlank(s.getEmail(), "Email");

        if (!Validatable.isValidEmail(s.getEmail())) {
            throw new InvalidInputException("Invalid email format");
        }

//Address is optional, but if present, require both fields
        if (s.getAddress() != null) {
            requireNotBlank(s.getAddress().getCity(), "City");
            requireNotBlank(s.getAddress().getStreet(), "Street");
        }
    }
}
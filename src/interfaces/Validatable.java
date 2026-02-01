package interfaces;

public interface Validatable<T> {
    void validate(T obj);

    //default method
    default void requireNotBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    //static method
    static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
package dto;

public class StudentCreditSummary {
    private final int studentId;
    private final String name;
    private final String email;
    private final int totalCredits;

    public StudentCreditSummary(int studentId, String name, String email, int totalCredits) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.totalCredits = totalCredits;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getTotalCredits() { return totalCredits; }

    @Override
    public String toString() {
        return name + " (" + email + ") => total credits: " + totalCredits;
    }
}
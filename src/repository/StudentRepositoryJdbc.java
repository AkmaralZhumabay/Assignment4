package repository;

import utils.DatabaseConnection;
import dto.StudentCreditSummary;
import exception.DatabaseOperationException;
import model.Address;
import model.Student;
import repository.interfaces.StudentRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryJdbc implements StudentRepository {


    @Override
    public int create(Student s) {
        String sqlStudent = "INSERT INTO students(name, email) VALUES (?, ?)";
        String sqlAddress = "INSERT INTO addresses(student_id, city, street) VALUES (?, ?, ?)";

        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);

            int studentId;
            try (PreparedStatement ps = c.prepareStatement(sqlStudent, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, s.getName());
                ps.setString(2, s.getEmail());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("No ID returned");
                    studentId = keys.getInt(1);
                }
            }

            if (s.getAddress() != null) {
                try (PreparedStatement psA = c.prepareStatement(sqlAddress)) {
                    psA.setInt(1, studentId);
                    psA.setString(2, s.getAddress().getCity());
                    psA.setString(3, s.getAddress().getStreet());
                    psA.executeUpdate();
                }
            }

            c.commit();
            return 1;

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB create student failed: " + e.getMessage());
        }
    }

    @Override
    public List<Student> getAll() {
        String sql = "SELECT s.id, s.name, s.email, a.city, a.street " +
                "FROM students s LEFT JOIN addresses a ON a.student_id = s.id";
        List<Student> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Address addr = null;
                String city = rs.getString("city");
                String street = rs.getString("street");
                if (city != null && street != null) {
                    addr = new Address(city, street);
                }
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        addr
                ));
            }
            return list;

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB read students failed: " + e.getMessage());
        }
    }

    @Override
    public Student getById(int id) {
        String sql = "SELECT s.id, s.name, s.email, a.city, a.street " +
                "FROM students s LEFT JOIN addresses a ON a.student_id = s.id " +
                "WHERE s.id = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;

                Address addr = null;
                String city = rs.getString("city");
                String street = rs.getString("street");
                if (city != null && street != null) {
                    addr = new Address(city, street);
                }

                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        addr
                );
            }

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB read student failed: " + e.getMessage());
        }
    }

    @Override
    public int update(int id, Student s) {
        String sqlStudent = "UPDATE students SET name=?, email=? WHERE id=?";
        String sqlUpsertAddress =
                "INSERT INTO addresses(student_id, city, street) VALUES (?, ?, ?) " +
                        "ON CONFLICT (student_id) DO UPDATE SET city=EXCLUDED.city, street=EXCLUDED.street";

        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);

            int rows;
            try (PreparedStatement ps = c.prepareStatement(sqlStudent)) {
                ps.setString(1, s.getName());
                ps.setString(2, s.getEmail());
                ps.setInt(3, id);
                rows = ps.executeUpdate();
            }

            if (s.getAddress() != null) {
                try (PreparedStatement psA = c.prepareStatement(sqlUpsertAddress)) {
                    psA.setInt(1, id);
                    psA.setString(2, s.getAddress().getCity());
                    psA.setString(3, s.getAddress().getStreet());
                    psA.executeUpdate();
                }
            }

            c.commit();
            return rows;

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB update student failed: " + e.getMessage());
        }
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB delete student failed: " + e.getMessage());
        }
    }

    @Override
    public boolean emailExists(String email) {
        String sql = "SELECT 1 FROM students WHERE email=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB email check failed: " + e.getMessage());
        }
    }

    @Override
    public StudentCreditSummary getStudentWithMostCredits() {
        String sql =
                "SELECT s.id, s.name, s.email, COALESCE(SUM(c.credits),0) AS total_credits " +
                        "FROM students s " +
                        "LEFT JOIN enrollments e ON e.student_id = s.id " +
                        "LEFT JOIN courses c ON c.id = e.course_id " +
                        "GROUP BY s.id, s.name, s.email " +
                        "ORDER BY total_credits DESC " +
                        "LIMIT 1";


        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) return null;
            return new StudentCreditSummary(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("total_credits")
            );

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB most credits query failed: " + e.getMessage());
        }
    }
}
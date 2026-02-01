package repository;

import utils.DatabaseConnection;
import exception.DatabaseOperationException;
import model.Enrollment;
import repository.interfaces.EnrollmentRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepositoryJdbc implements EnrollmentRepository {

    @Override
    public int create(Enrollment e) {
        String sql = "INSERT INTO enrollments(student_id, course_id) VALUES (?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            return ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseOperationException("DB create enrollment failed: " + ex.getMessage());
        }
    }

    @Override
    public List<Enrollment> getAll() {
        String sql = "SELECT id, student_id, course_id FROM enrollments";
        List<Enrollment> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Enrollment(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id")
                ));
            }
            return list;


        } catch (SQLException e) {
            throw new DatabaseOperationException("DB read enrollments failed: " + e.getMessage());
        }
    }

    @Override
    public Enrollment getById(int id) {
        String sql = "SELECT id, student_id, course_id FROM enrollments WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {


            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Enrollment(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id")
                );
            }

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB read enrollment failed: " + e.getMessage());
        }
    }

    @Override
    public int update(int id, Enrollment e) {
        String sql = "UPDATE enrollments SET student_id=?, course_id=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setInt(3, id);
            return ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseOperationException("DB update enrollment failed: " + ex.getMessage());
        }
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM enrollments WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB delete enrollment failed: " + e.getMessage());
        }
    }

    @Override
    public boolean studentExists(int studentId) {
        String sql = "SELECT 1 FROM students WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB student exists check failed: " + e.getMessage());
        }
    }

    @Override
    public boolean courseExists(int courseId) {
        String sql = "SELECT 1 FROM courses WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB course exists check failed: " + e.getMessage());
        }
    }

    @Override
    public boolean enrollmentExists(int studentId, int courseId) {
        String sql = "SELECT 1 FROM enrollments WHERE student_id=? AND course_id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB enrollment exists check failed: " + e.getMessage());
        }
    }

    @Override
    public int deleteByStudentAndCourse(int studentId, int courseId) {
        String sql = "DELETE FROM enrollments WHERE student_id=? AND course_id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB delete enrollment by keys failed: " + e.getMessage());
        }
    }
}
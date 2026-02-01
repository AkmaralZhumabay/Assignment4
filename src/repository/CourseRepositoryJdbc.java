package repository;

import utils.DatabaseConnection;
import exception.DatabaseOperationException;
import model.Course;
import repository.interfaces.CourseRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryJdbc implements CourseRepository {

    @Override
    public int create(Course course) {
        String sql = "INSERT INTO courses(name, credits) VALUES (?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, course.getName());
            ps.setInt(2, course.getCredits());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB create course failed: " + e.getMessage());
        }
    }

    @Override
    public List<Course> getAll() {
        String sql = "SELECT id, name, credits FROM courses";
        List<Course> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Course(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("credits")
                ));
            }
            return list;

        } catch (SQLException e) {
            throw new DatabaseOperationException("DB read courses failed: " + e.getMessage());
        }
    }

    @Override
    public Course getById(int id) {
        String sql = "SELECT id, name, credits FROM courses WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Course(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("credits")
                );
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB read course failed: " + e.getMessage());
        }
    }

    @Override
    public int update(int id, Course course) {
        String sql = "UPDATE courses SET name=?, credits=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, course.getName());
            ps.setInt(2, course.getCredits());
            ps.setInt(3, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB update course failed: " + e.getMessage());
        }
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM courses WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("DB delete course failed: " + e.getMessage());
        }
    }
}
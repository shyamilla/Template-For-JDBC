package com.jdbc.template.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.stereotype.Repository;

import com.jdbc.template.model.Student;

/**
 * ============================================================
 * APPROACH 1 — WITHOUT JdbcTemplate (Plain / Raw JDBC)
 * ============================================================
 * Uses raw JDBC APIs directly:
 * - DataSource → factory for physical DB connections
 * - Connection → single DB connection from the pool
 * - PreparedStatement → compiled, parameterized SQL
 * - ResultSet → row-by-row result of a SELECT query
 *
 * Key points:
 * • Every SQL operation requires manual try-with-resources.
 * • Generated keys must be retrieved manually from ResultSet.
 * • SQLExceptions are checked — must be caught or declared.
 * • No Spring magic; this is pure Java JDBC.
 *
 * TO ACTIVATE THIS APPROACH:
 * 1. Add @Primary to this class.
 * 2. Remove @Primary from StudentRepository (Approach 2).
 * ============================================================
 */
@Repository
public class StudentRepositoryRaw implements StudentDao {

    // DataSource is auto-configured by Spring Boot from application.properties.
    // It manages a connection pool (HikariCP by default).
    private final DataSource dataSource;

    public StudentRepositoryRaw(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // ----------------------------------------------------------
    // CREATE — INSERT a new student row
    // ----------------------------------------------------------
    @Override
    public Student save(Student student) {

        String sql = "INSERT INTO student(student_name, student_age) VALUES (?, ?)";

        // try-with-resources → auto-closes Connection and PreparedStatement
        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, student.getStudentName());
            ps.setInt(2, student.getStudentAge());
            ps.executeUpdate();

            // Retrieve the auto-generated primary key from the DB
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    student.setStudentId(generatedKeys.getLong(1));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error saving student: " + e.getMessage(), e);
        }

        return student;
    }

    // ----------------------------------------------------------
    // READ ALL — SELECT all student rows
    // ----------------------------------------------------------
    @Override
    public List<Student> findAll() {

        String sql = "SELECT * FROM student";
        List<Student> students = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            // Iterate every row and map it to a Student object
            while (rs.next()) {
                students.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all students: " + e.getMessage(), e);
        }

        return students;
    }

    // ----------------------------------------------------------
    // READ ONE — SELECT a single student by primary key
    // ----------------------------------------------------------
    @Override
    public Student findById(Long studentId) {

        String sql = "SELECT * FROM student WHERE student_id = ?";

        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching student by ID: " + e.getMessage(), e);
        }

        throw new RuntimeException("Student not found with ID: " + studentId);
    }

    // ----------------------------------------------------------
    // UPDATE — modify an existing student row
    // ----------------------------------------------------------
    @Override
    public Student update(Student student) {

        String sql = "UPDATE student SET student_name = ?, student_age = ? WHERE student_id = ?";

        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getStudentName());
            ps.setInt(2, student.getStudentAge());
            ps.setLong(3, student.getStudentId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating student: " + e.getMessage(), e);
        }

        return student;
    }

    // ----------------------------------------------------------
    // DELETE — remove a student row by primary key
    // Returns: number of rows affected (1 = deleted, 0 = not found)
    // ----------------------------------------------------------
    @Override
    public int delete(Long studentId) {

        String sql = "DELETE FROM student WHERE student_id = ?";

        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, studentId);
            return ps.executeUpdate(); // returns count of affected rows

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting student: " + e.getMessage(), e);
        }
    }

    // ----------------------------------------------------------
    // Helper — maps one ResultSet row → Student object
    // (Replaces StudentRowMapper; only used internally here)
    // ----------------------------------------------------------
    private Student mapRow(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setStudentId(rs.getLong("student_id"));
        student.setStudentName(rs.getString("student_name"));
        student.setStudentAge(rs.getInt("student_age"));
        return student;
    }
}

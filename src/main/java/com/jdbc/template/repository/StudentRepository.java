package com.jdbc.template.repository;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jdbc.template.mapper.StudentRowMapper;
import com.jdbc.template.model.Student;

import lombok.RequiredArgsConstructor;

/**
 * ============================================================
 * APPROACH 2 — WITH JdbcTemplate  ← CURRENTLY ACTIVE (@Primary)
 * ============================================================
 * Uses Spring's JdbcTemplate, which is a thin wrapper over plain JDBC.
 * It eliminates the repetitive boilerplate from Approach 1:
 *   ✔ No manual Connection management (Spring handles open/close)
 *   ✔ No try-catch for SQLException (converted to DataAccessException)
 *   ✔ No manual ResultSet iteration (RowMapper does it)
 *   ✔ Same SQL strings — you still write SQL yourself
 *
 * Key JdbcTemplate methods used:
 *   • jdbcTemplate.update(sql, args...)   → INSERT / UPDATE / DELETE
 *   • jdbcTemplate.query(sql, rowMapper)  → SELECT returning List
 *   • jdbcTemplate.queryForObject(...)    → SELECT returning single row
 *
 * @Primary → Spring injects this bean wherever StudentDao is required.
 *
 * TO SWITCH APPROACH: Remove @Primary from here and add it to
 *   StudentRepositoryRaw (Approach 1) or StudentJpaDaoImpl (Approach 3).
 * ============================================================
 */
@Repository
@Primary
@RequiredArgsConstructor
public class StudentRepository implements StudentDao {

    // JdbcTemplate wraps the DataSource and handles connections internally
    private final JdbcTemplate jdbcTemplate;

    // RowMapper converts each ResultSet row into a Student object
    private final StudentRowMapper rowMapper;

    // ----------------------------------------------------------
    // CREATE — INSERT a new student row
    // ----------------------------------------------------------
    @Override
    public Student save(Student student) {

        String sql = "INSERT INTO student(student_name, student_age) VALUES (?, ?)";

        // update() is used for INSERT / UPDATE / DELETE
        // ? placeholders are filled left-to-right by the varargs
        jdbcTemplate.update(
                sql,
                student.getStudentName(),
                student.getStudentAge());

        return student;
    }

    // ----------------------------------------------------------
    // READ ALL — SELECT all student rows
    // ----------------------------------------------------------
    @Override
    public List<Student> findAll() {

        String sql = "SELECT * FROM student";

        // query() executes SELECT and maps every row via StudentRowMapper
        return jdbcTemplate.query(sql, rowMapper);
    }

    // ----------------------------------------------------------
    // READ ONE — SELECT a single student by primary key
    // ----------------------------------------------------------
    @Override
    public Student findById(Long studentId) {

        String sql = "SELECT * FROM student WHERE student_id = ?";

        // queryForObject() expects exactly one row; throws if 0 or >1 rows
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                studentId);
    }

    // ----------------------------------------------------------
    // UPDATE — modify an existing student row
    // ----------------------------------------------------------
    @Override
    public Student update(Student student) {

        String sql = "UPDATE student SET student_name = ?, student_age = ? WHERE student_id = ?";

        jdbcTemplate.update(
                sql,
                student.getStudentName(),
                student.getStudentAge(),
                student.getStudentId());

        return student;
    }

    // ----------------------------------------------------------
    // DELETE — remove a student row by primary key
    // Returns: number of rows affected
    // ----------------------------------------------------------
    @Override
    public int delete(Long studentId) {

        String sql = "DELETE FROM student WHERE student_id = ?";

        return jdbcTemplate.update(sql, studentId);
    }
}
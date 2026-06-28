package com.jdbc.template.repository;

import java.util.List;

import com.jdbc.template.model.Student;

/**
 * ============================================================
 * Common DAO interface implemented by all three approaches:
 *
 *  Approach 1 → StudentRepositoryRaw   (Without JdbcTemplate)
 *  Approach 2 → StudentRepository      (With JdbcTemplate)  ← @Primary (active)
 *  Approach 3 → StudentJpaDaoImpl      (Spring Data JPA)
 *
 * To switch approach: move @Primary to the desired repository class.
 * ============================================================
 */
public interface StudentDao {

    Student save(Student student);

    List<Student> findAll();

    Student findById(Long studentId);

    Student update(Student student);

    int delete(Long studentId);
}

package com.jdbc.template.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.jdbc.template.model.Student;

import lombok.RequiredArgsConstructor;

/**
 * ============================================================
 * APPROACH 3 — WITH Spring Data JPA (Adapter / Wrapper)
 * ============================================================
 * Adapts StudentRepositoryJpa (JpaRepository) to the StudentDao
 * interface so the same StudentService works for all approaches.
 *
 * How JPA differs from Approaches 1 & 2:
 *   • No SQL strings — Hibernate generates SQL from @Entity mappings.
 *   • findById() returns Optional<Student>, not Student directly.
 *   • save() handles both INSERT and UPDATE (by checking the @Id).
 *   • delete uses existsById() + deleteById() (both void-based).
 *   • Needs @Entity, @Table, @Id, @Column on the Student class.
 *   • Needs spring-boot-starter-data-jpa in pom.xml.
 *
 * TO ACTIVATE THIS APPROACH:
 *   1. Add @Primary to this class  (line below — uncomment it).
 *   2. Remove @Primary from StudentRepository (Approach 2).
 *   3. Add @Entity + @Id etc. annotations to Student.java.
 *   4. Set spring.jpa.hibernate.ddl-auto=update in application.properties.
 * ============================================================
 */
@Repository
// @Primary   // ← Uncomment to activate Approach 3
@RequiredArgsConstructor
public class StudentJpaDaoImpl implements StudentDao {

    // Spring Data JPA auto-implements this interface at runtime (Hibernate)
    private final StudentRepositoryJpa jpaRepository;

    // ----------------------------------------------------------
    // CREATE / UPDATE — JPA save() does INSERT if ID is null,
    //                   or UPDATE (merge) if ID already exists.
    // ----------------------------------------------------------
    @Override
    public Student save(Student student) {
        return jpaRepository.save(student);
    }

    // ----------------------------------------------------------
    // READ ALL — Hibernate generates: SELECT * FROM student
    // ----------------------------------------------------------
    @Override
    public List<Student> findAll() {
        return jpaRepository.findAll();
    }

    // ----------------------------------------------------------
    // READ ONE — Hibernate generates: SELECT * FROM student WHERE student_id = ?
    // findById() returns Optional<Student> → we unwrap with orElseThrow
    // ----------------------------------------------------------
    @Override
    public Student findById(Long studentId) {
        return jpaRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException(
                        "Student not found with ID: " + studentId));
    }

    // ----------------------------------------------------------
    // UPDATE — JPA save() with an existing ID performs an UPDATE.
    // Hibernate generates: UPDATE student SET ... WHERE student_id = ?
    // ----------------------------------------------------------
    @Override
    public Student update(Student student) {
        return jpaRepository.save(student); // same as save() — JPA merges by ID
    }

    // ----------------------------------------------------------
    // DELETE — existsById() checks presence first, then deleteById()
    // Returns: 1 if deleted, 0 if student not found
    // ----------------------------------------------------------
    @Override
    public int delete(Long studentId) {
        if (jpaRepository.existsById(studentId)) {
            jpaRepository.deleteById(studentId);
            return 1; // 1 row deleted
        }
        return 0; // student not found
    }
}

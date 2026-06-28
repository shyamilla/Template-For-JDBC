package com.jdbc.template.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jdbc.template.model.Student;

/**
 * ============================================================
 * APPROACH 3 — SPRING DATA JPA : Base Repository Interface
 * ============================================================
 * Extends JpaRepository<Entity, PrimaryKeyType>.
 *
 * Spring Data JPA auto-generates the implementation at runtime.
 * You get ALL standard CRUD operations for FREE — no SQL needed:
 *
 *   save(entity)         → INSERT or UPDATE (merge by ID)
 *   findById(id)         → SELECT WHERE id = ?  (returns Optional<T>)
 *   findAll()            → SELECT * FROM table
 *   deleteById(id)       → DELETE WHERE id = ?
 *   existsById(id)       → SELECT COUNT WHERE id = ?
 *   count()              → SELECT COUNT(*)
 *   ... and many more
 *
 * You can also declare custom query methods by naming convention:
 *   findByStudentName(String name)
 *   findByStudentAgeLessThan(int age)
 *   etc. — Spring generates SQL automatically from the method name.
 *
 * This interface is used internally by StudentJpaDaoImpl.
 * ============================================================
 */
public interface StudentRepositoryJpa extends JpaRepository<Student, Long> {

    // No methods needed — JpaRepository already provides full CRUD.
    // Add custom query methods here if required, e.g.:
    // List<Student> findByStudentName(String studentName);
}

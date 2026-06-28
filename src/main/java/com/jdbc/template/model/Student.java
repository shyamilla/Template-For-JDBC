package com.jdbc.template.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * ============================================================
 * Student Entity
 * ============================================================
 * The JPA annotations below are REQUIRED for Approach 3 (Spring JPA).
 * They are safely ignored by Approaches 1 & 2 (plain JDBC / JdbcTemplate).
 *
 * @Entity  → marks this class as a JPA-managed entity (DB table)
 * @Table   → maps to the "student" table in the database
 * @Id     → marks the primary key field
 * @GeneratedValue(IDENTITY) → auto-increment PK (MySQL AUTO_INCREMENT)
 * @Column  → maps field to the exact DB column name
 * ============================================================
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "student_age")
    private Integer studentAge;
}

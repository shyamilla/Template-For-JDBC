package com.jdbc.template.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jdbc.template.model.Student;
import com.jdbc.template.repository.StudentDao;
import com.jdbc.template.service.StudentService;

import lombok.RequiredArgsConstructor;

/**
 * ============================================================
 * StudentServiceImpl — works with ALL THREE approaches
 * ============================================================
 * This service depends on StudentDao (the common interface).
 * Spring injects whichever repository is marked @Primary:
 *
 *   Approach 1 → StudentRepositoryRaw   (Without JdbcTemplate)
 *   Approach 2 → StudentRepository      (With JdbcTemplate)  ← active
 *   Approach 3 → StudentJpaDaoImpl      (Spring Data JPA)
 *
 * To switch: move @Primary to the desired repository class.
 * No changes needed here when switching approaches.
 * ============================================================
 */
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentDao studentDao;

    @Override
    public Student saveStudent(Student student) {
        return studentDao.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDao.findAll();
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentDao.findById(studentId);
    }

    @Override
    public Student updateStudent(Long studentId, Student student) {
        student.setStudentId(studentId);
        return studentDao.update(student);
    }

    @Override
    public boolean deleteStudent(Long studentId) {
        return studentDao.delete(studentId) > 0;
    }
}
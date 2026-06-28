package com.jdbc.template.service;

import java.util.List;

import com.jdbc.template.model.Student;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long studentId);

    Student updateStudent(Long studentId, Student student);

    boolean  deleteStudent(Long studentId);
}
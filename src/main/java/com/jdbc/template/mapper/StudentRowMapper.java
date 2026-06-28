package com.jdbc.template.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.jdbc.template.model.Student;

@Component
public class StudentRowMapper implements RowMapper<Student> {

    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {

        Student student = new Student();

        student.setStudentId(rs.getLong("student_id"));
        student.setStudentName(rs.getString("student_name"));
        student.setStudentAge(rs.getInt("student_age"));

        return student;
    }
}
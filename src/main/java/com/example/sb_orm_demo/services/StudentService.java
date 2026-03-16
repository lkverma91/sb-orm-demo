package com.example.sb_orm_demo.services;

import com.example.sb_orm_demo.dto.StudentDTO;

import java.util.List;

public interface StudentService {
    StudentDTO saveStudent(StudentDTO studentDto);

    List<StudentDTO> getAllStudents();
}

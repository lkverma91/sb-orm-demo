package com.example.sb_orm_demo.controller;

import com.example.sb_orm_demo.dto.StudentDTO;
import com.example.sb_orm_demo.services.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/save")
    public StudentDTO saveStudent(@RequestBody StudentDTO studentDto) {

        return studentService.saveStudent(studentDto);
    }

    @GetMapping("/list")
    public List<StudentDTO> getAllStudents() {
        List<StudentDTO> list = studentService.getAllStudents();

        return list;
    }
}

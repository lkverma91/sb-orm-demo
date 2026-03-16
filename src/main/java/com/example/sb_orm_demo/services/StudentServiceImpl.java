package com.example.sb_orm_demo.services;

import com.example.sb_orm_demo.dto.StudentDTO;
import com.example.sb_orm_demo.entity.Student;
import com.example.sb_orm_demo.mapper.StudentMapper;
import com.example.sb_orm_demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper mapper;
    @Override
    public StudentDTO saveStudent(StudentDTO studentDto) {
        Student student = mapper.toEntity(studentDto);

        if (student.getCourses() != null) {
            student.getCourses().forEach(course -> course.setStudent(student));
        }

        Student student1 = studentRepository.save(student);
        return mapper.toDto(student1);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(mapper::toDto).toList();
    }
}
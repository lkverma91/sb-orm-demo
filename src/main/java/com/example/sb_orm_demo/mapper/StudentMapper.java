package com.example.sb_orm_demo.mapper;

import com.example.sb_orm_demo.dto.StudentDTO;
import com.example.sb_orm_demo.entity.Student;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

//@Mapper(componentModel = "spring", uses = CourseMapper.class)
@Mapper(componentModel = "spring" )
public interface StudentMapper {
    Student toEntity(StudentDTO studentDto);
    StudentDTO toDto(Student student);

//    @AfterMapping
//    default void linkCourses(@MappingTarget Student student) {
//        if (student.getCourses() != null) {
//            student.getCourses().forEach(course -> course.setStudent(student));
//        }
//    }
}


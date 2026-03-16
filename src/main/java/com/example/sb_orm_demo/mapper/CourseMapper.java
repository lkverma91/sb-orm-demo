package com.example.sb_orm_demo.mapper;

import com.example.sb_orm_demo.dto.CourseDTO;
import com.example.sb_orm_demo.entity.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    Course toEntity(CourseDTO courseDTO);
    CourseDTO toDto(Course course);
}

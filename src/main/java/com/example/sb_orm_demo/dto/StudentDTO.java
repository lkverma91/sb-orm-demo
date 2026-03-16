package com.example.sb_orm_demo.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    private List<CourseDTO> courses=new ArrayList<>();

}

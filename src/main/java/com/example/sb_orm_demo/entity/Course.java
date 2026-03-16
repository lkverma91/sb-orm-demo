package com.example.sb_orm_demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String courseName;

    private String duration;

    // Many courses belong to one student
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;




}

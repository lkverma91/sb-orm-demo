package com.example.sb_orm_demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    // One student can have multiple courses
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Course> courses= new ArrayList<>();

//    public void addCourse(Course course) {
//        courses.add(course);
//        course.setStudent(this);
//    }

//    public Student() {}
//
//    public Student(Long id, String name, String email, List<Course> courses) {
//        this.id = id;
//        this.name = name;
//        this.email = email;
//        this.courses = courses;
//    }

}

package com.example.sb_orm_demo.repository;

import com.example.sb_orm_demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

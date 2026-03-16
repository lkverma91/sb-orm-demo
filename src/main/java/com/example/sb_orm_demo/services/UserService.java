package com.example.sb_orm_demo.services;

import com.example.sb_orm_demo.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO createUser(UserDTO userDTO);

    List<UserDTO> getAllUsers();

    UserDTO updateUser(Long id, UserDTO userDTO);

    UserDTO getUserById(Long id);
}

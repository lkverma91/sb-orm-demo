package com.example.sb_orm_demo.mapper;

import com.example.sb_orm_demo.dto.UsersDto;
import com.example.sb_orm_demo.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsersMapper {
    UsersDto toDto(User user);
    User toEntity(UsersDto userDto);

}

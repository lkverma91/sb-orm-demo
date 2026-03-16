package com.example.sb_orm_demo.mapper;
import com.example.sb_orm_demo.dto.AddressDto;
import com.example.sb_orm_demo.dto.UserDTO;
import com.example.sb_orm_demo.entity.Address;
import com.example.sb_orm_demo.entity.User;
import lombok.Builder;

@Builder
public class UserMapper {
    public static User toEntity(UserDTO userDTO) {

        Address address = Address.builder()
                .city(userDTO.getAddress().getCity())
                .state(userDTO.getAddress().getState())
                .country((userDTO.getAddress().getCountry()))
                .build();

        return User.builder()
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .address(address)
                .build();
    }

    public static UserDTO toDTO(User user) {
        AddressDto address = AddressDto.builder()
                .id(user.getAddress().getId())
                .city(user.getAddress().getCity())
                .state(user.getAddress().getState())
                .country(user.getAddress().getCountry())
                .build();

        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        userDTO.setAddress(address);
        return userDTO;
    }
}

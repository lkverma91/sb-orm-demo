package com.example.sb_orm_demo.dto;

import com.example.sb_orm_demo.dto.AddressDto;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private AddressDto address;

}

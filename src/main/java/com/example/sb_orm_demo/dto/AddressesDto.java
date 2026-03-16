package com.example.sb_orm_demo.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressesDto {
    private Long id;
    private String city;
    private String state;
    private String country;
}

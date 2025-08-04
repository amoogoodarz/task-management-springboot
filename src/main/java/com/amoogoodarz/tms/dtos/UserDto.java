package com.amoogoodarz.tms.dtos;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@AllArgsConstructor
@Builder

@Data
public class UserDto {

    private String name;
    private String email;

}

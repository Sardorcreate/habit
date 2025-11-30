package com.company.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateDto {

    private String email;
    private String password;
    private String name;

}

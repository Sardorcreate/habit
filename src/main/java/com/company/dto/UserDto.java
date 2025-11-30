package com.company.dto;

import com.company.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private long id;
    private String email;
    private String password;
    private String name;
    private Role role;

}

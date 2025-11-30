package com.company.dto;

import com.company.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JWTDto {

    private long id;
    private String email;
    private Role role;

}

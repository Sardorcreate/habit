package com.company.mapper;

import com.company.dto.UserCreateDto;
import com.company.dto.UserDto;
import com.company.entity.User;
import com.company.enums.Role;
import com.company.util.MD5Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    public User dtoToEntityCreate(UserCreateDto userDto) {

        String md5 = MD5Util.getMd5(userDto.getPassword());

        User user = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(md5);
        user.setRole(Role.USER);

        return user;
    }

    public UserDto entityToDto(User save) {

        UserDto userDto = new UserDto();
        userDto.setId(save.getId());
        userDto.setName(save.getName());
        userDto.setEmail(save.getEmail());
        userDto.setRole(save.getRole());

        return userDto;
    }
}

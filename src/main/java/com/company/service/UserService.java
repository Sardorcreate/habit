package com.company.service;

import com.company.dto.UserCreateDto;
import com.company.dto.UserDto;
import com.company.entity.User;
import com.company.mapper.UserMapper;
import com.company.repository.UserRepository;
import com.company.util.MD5Util;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public ResponseEntity<?> createUser(UserCreateDto userDto) {

        Optional<User> byEmail = userRepository.findByEmail(userDto.getEmail());

        if (byEmail.isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        User user = userMapper.dtoToEntityCreate(userDto);

        User save = userRepository.save(user);

        UserDto dto = userMapper.entityToDto(save);

        return ResponseEntity.ok().body(dto);
    }

    public ResponseEntity<?> getUser(String email, String password) {

        Optional<User> byId = userRepository.findByEmail(email);
        String md5 = MD5Util.getMd5(password);

        if (byId.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = byId.get();

        if (!user.getPassword().equals(md5)) {
            return ResponseEntity.badRequest().body("Wrong password");
        }

        UserDto userDto = userMapper.entityToDto(byId.get());

        return ResponseEntity.ok().body(userDto);
    }
}

package org.example.mapper;

import org.example.model.dto.UserDto;
import org.example.model.entity.User;

public class UserMapper {

    public static UserDto toDto(
            User user){

        UserDto dto =
                new UserDto();

        dto.setName(
                user.getName()
        );

        dto.setEmail(
                user.getEmail()
        );

        dto.setPhone(
                user.getPhone()
        );

        return UserMapper.toDto(user);

    }

}
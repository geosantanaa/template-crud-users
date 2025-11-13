package com.example.users.mapper;

import com.example.users.user.UserModel;
import com.example.users.user.UserRequestDTO;
import com.example.users.user.UserResponseDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    @Autowired
    private ModelMapper mapper;

    public UserModel toEntity(UserRequestDTO dto) {
        return mapper.map(dto, UserModel.class);
    }

    public UserResponseDTO toDto(UserModel entity) {
        return mapper.map(entity, UserResponseDTO.class);
    }
}

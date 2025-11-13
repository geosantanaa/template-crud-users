package com.example.users.user;

import com.example.users.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private UserMapper mapper;

    public UserResponseDTO createUser(UserRequestDTO dto) {
        UserModel user = mapper.toEntity(dto);
        UserModel userSave = repository.save(user);
        UserResponseDTO response = mapper.toDto(userSave);
        response.setLoggedIn(true);
        return response;
    }

    public UserResponseDTO findById(Long id) {
        UserModel user = repository.findById(id).orElse(null);
        if (user == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        return mapper.toDto(user);
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {
        UserModel user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setSenha(dto.getSenha());

        UserModel userUpdate = repository.save(user);
        return mapper.toDto(userUpdate);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado");
        }
        repository.deleteById(id);
    }

    public List<UserResponseDTO> listUsers() {
        List<UserModel> users = repository.findAll();
        List<UserResponseDTO> dtos = new ArrayList<>();

        for (UserModel userListDtos : users) {
            UserResponseDTO dto = mapper.toDto(userListDtos);
            dtos.add(dto);
        }
        return dtos;
    }
}

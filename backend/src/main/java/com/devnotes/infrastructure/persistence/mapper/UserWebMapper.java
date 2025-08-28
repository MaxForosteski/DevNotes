package com.devnotes.infrastructure.persistence.mapper;

import com.devnotes.domain.model.User;
import com.devnotes.infrastructure.web.dto.UserRequestDTO;
import com.devnotes.infrastructure.web.dto.UserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UserWebMapper {

    public User toDomain(UserRequestDTO userRequestDTO){
        User user = new User();

        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(userRequestDTO.getPassword());

        return user;
    }

    public UserResponseDTO toResponseDTO(User user) {
        UserResponseDTO userResponseDTO = new UserResponseDTO();

        userResponseDTO.setId(user.getId());
        userResponseDTO.setName(user.getName());
        userResponseDTO.setEmail(user.getEmail());

        return userResponseDTO;
    }
}

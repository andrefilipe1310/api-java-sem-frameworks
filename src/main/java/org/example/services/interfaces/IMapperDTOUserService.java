package org.example.services.interfaces;

import org.example.dtos.UserCreateDTO;
import org.example.dtos.UserResponseDTO;
import org.example.models.User;

public interface IMapperDTOUserService {

    public UserResponseDTO toDTO(User user);
    public User toEntity(UserCreateDTO dto);
}

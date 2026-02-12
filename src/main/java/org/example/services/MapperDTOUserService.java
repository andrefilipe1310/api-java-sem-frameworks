package org.example.services;

import org.example.dtos.UserCreateDTO;
import org.example.dtos.UserResponseDTO;
import org.example.models.User;
import org.example.services.interfaces.IMapperDTOUserService;

public class MapperDTOUserService implements IMapperDTOUserService {

    public MapperDTOUserService(){

    }


    public UserResponseDTO toDTO(User user) {
        return new UserResponseDTO(user.getName(), user.getEmail());
    }


    public User toEntity(UserCreateDTO dto) {
        return new User(dto.name(), dto.email());
    }

}

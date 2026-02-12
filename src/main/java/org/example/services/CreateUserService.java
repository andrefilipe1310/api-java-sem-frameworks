package org.example.services;

import org.example.dtos.UserCreateDTO;
import org.example.dtos.UserResponseDTO;
import org.example.models.User;
import org.example.repositories.IUserRepository;
import org.example.services.interfaces.IMapperDTOUserService;


public class CreateUserService {

    private final IUserRepository userRepository;
    private final IMapperDTOUserService mapperDTOUserService;

    public CreateUserService(IUserRepository userRepository, IMapperDTOUserService mapperDTOUserService) {
        this.userRepository = userRepository;
        this.mapperDTOUserService = mapperDTOUserService;
    }


    public UserResponseDTO execute(UserCreateDTO dto) {
        User user = mapperDTOUserService.toEntity(dto);
        return mapperDTOUserService.toDTO(userRepository.save(user));
    }

}

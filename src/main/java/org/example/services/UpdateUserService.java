package org.example.services;

import org.example.dtos.UserCreateDTO;
import org.example.dtos.UserResponseDTO;
import org.example.models.User;
import org.example.repositories.IUserRepository;
import org.example.services.interfaces.IMapperDTOUserService;

public class UpdateUserService {

    private final IUserRepository userRepository;
    private final IMapperDTOUserService mapperDTOUserService;


    public UpdateUserService(final IUserRepository userRepository,
                               final IMapperDTOUserService mapperDTOUserService) {
        this.mapperDTOUserService = mapperDTOUserService;
        this.userRepository = userRepository;
    }

    public UserResponseDTO execute(UserCreateDTO userCreateDTO, Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> {
                    return new RuntimeException("Entidade user não encontrada");
                }
        );

        if (userCreateDTO.name() != null) {
            user.setName(userCreateDTO.name());
        }
        if (userCreateDTO.email() != null) {
            user.setEmail(user.getEmail());
        }

        return mapperDTOUserService.toDTO(userRepository.save(user));

    }
}

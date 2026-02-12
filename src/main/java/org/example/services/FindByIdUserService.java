package org.example.services;

import org.example.dtos.UserResponseDTO;
import org.example.models.User;
import org.example.repositories.IUserRepository;
import org.example.services.interfaces.IMapperDTOUserService;

public class FindByIdUserService {

    private final IUserRepository userRepository;
    private final IMapperDTOUserService mapperDTOUserService;


    public FindByIdUserService(final IUserRepository userRepository,
                              final IMapperDTOUserService mapperDTOUserService) {
        this.mapperDTOUserService = mapperDTOUserService;
        this.userRepository = userRepository;
    }


    public UserResponseDTO execute(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> {
                    return new RuntimeException("Entidade user não encontrada");
                }
        );

        return mapperDTOUserService.toDTO(user);
    }
}

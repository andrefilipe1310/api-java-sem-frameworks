package org.example.services;

import org.example.dtos.UserResponseDTO;
import org.example.models.User;
import org.example.repositories.IUserRepository;

import java.util.ArrayList;
import java.util.List;

public class FindAllUserService {

    private final IUserRepository userRepository;
    private final MapperDTOUserService mapperDTOUserService;


    public FindAllUserService(final IUserRepository userRepository,
                              final MapperDTOUserService mapperDTOUserService) {
        this.mapperDTOUserService = mapperDTOUserService;
        this.userRepository = userRepository;
    }


    public List<UserResponseDTO> execute() {
        List<User> users = userRepository.findAll();

        List<UserResponseDTO> usersResponseDto = new ArrayList<>();
        for (User user : users) {
            usersResponseDto.add(mapperDTOUserService.toDTO(user));
        }

        return usersResponseDto;
    }
}

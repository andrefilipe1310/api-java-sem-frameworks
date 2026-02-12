package org.example.services;

import org.example.repositories.IUserRepository;
import org.example.services.interfaces.IMapperDTOUserService;

public class DeleteByIdUserService {

    private final IUserRepository userRepository;
    private final IMapperDTOUserService mapperDTOUserService;


    public DeleteByIdUserService(final IUserRepository userRepository,
                             final IMapperDTOUserService mapperDTOUserService) {
        this.mapperDTOUserService = mapperDTOUserService;
        this.userRepository = userRepository;
    }

    public void execute(Long id) {
        userRepository.deleteById(id);
    }
}

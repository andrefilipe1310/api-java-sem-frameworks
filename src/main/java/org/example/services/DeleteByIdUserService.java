package org.example.services;

import org.example.repositories.IUserRepository;

public class DeleteByIdUserService {

    private final IUserRepository userRepository;
    private final MapperDTOUserService mapperDTOUserService;


    public DeleteByIdUserService(final IUserRepository userRepository,
                             final MapperDTOUserService mapperDTOUserService) {
        this.mapperDTOUserService = mapperDTOUserService;
        this.userRepository = userRepository;
    }

    public void execute(Long id) {
        userRepository.deleteById(id);
    }
}

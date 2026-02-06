package org.example.repositories;

import org.example.models.User;

import java.util.List;
import java.util.Optional;

public interface IUserRepository {

    User save(User user);
    Optional<User> findById(Long id);
    List<User> findAll();
    Void deleteById(Long id);
}

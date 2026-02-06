package org.example.repositories;

import org.example.models.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class UserRepositoryInMemory  implements IUserRepository{

    private final Map<Long, User> storage = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);


    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(seq.getAndIncrement());
        }


       storage.put(user.getId(), user);
       return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Void deleteById(Long id) {
        storage.remove(id);
        return null;
    }
}

package com.example.ecommerce.services;

import com.example.ecommerce.entities.User;
import com.example.ecommerce.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(long id) {
        return repository.findById(id).get();
    }

    public void save(User user) {
        repository.save(user);
    }

    public void update(User newUser, long id) {
        User user = repository.findById(id).get();

        user.setEmail(newUser.getEmail());
        user.setName(newUser.getName());
        user.setPassword(newUser.getPassword());

        repository.save(user);
    }

    public void deleteById(long id) {
        repository.deleteById(id);
    }
}

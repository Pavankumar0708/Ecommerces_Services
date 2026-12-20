
package com.Ecommerce.Ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Ecommerce.Ecommerce.entity.User;
import com.Ecommerce.Ecommerce.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User addUser(User user) {
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUserById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("User not found"));
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}

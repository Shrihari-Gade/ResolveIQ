package com.resolveiq.service;

import com.resolveiq.entity.User;

import java.util.List;
import java.util.Optional;
import com.resolveiq.entity.User;

public interface UserService {

    List<User> getAllUsers();

    Optional<User> getUserById(Long id);

    Optional<User> getUserByEmail(String email);

    boolean existsByEmail(String email);
    
    User registerUser(User user);
}

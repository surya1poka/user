package com.myspace.diaspore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.myspace.diaspore.model.User;
import com.myspace.diaspore.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User save(User user) {
        return repo.save(user);
    }

    public List<User> findAll() {
        return repo.findAll();
    }
}
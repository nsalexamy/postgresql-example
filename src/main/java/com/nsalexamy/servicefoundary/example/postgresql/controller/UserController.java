package com.nsalexamy.servicefoundary.example.postgresql.controller;

import com.nsalexamy.servicefoundary.example.postgresql.entity.User;
import com.nsalexamy.servicefoundary.example.postgresql.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return userRepository.save(user);
    }


}

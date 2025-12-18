package com.skillswap.controller;

import com.skillswap.model.AppUser;  // CHANGE: User → AppUser
import com.skillswap.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public AppUser createUser(@RequestBody AppUser user) {  // CHANGE: User → AppUser
        return userRepository.save(user);
    }

    @GetMapping
    public List<AppUser> getAllUsers() {  // CHANGE: User → AppUser
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public AppUser getUserById(@PathVariable UUID id) {  // CHANGE: User → AppUser
        return userRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {
        userRepository.deleteById(id);
    }
}
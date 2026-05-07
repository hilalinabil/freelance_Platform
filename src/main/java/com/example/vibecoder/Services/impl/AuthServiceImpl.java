package com.example.vibecoder.Services.impl;

import com.example.vibecoder.Services.AuthService;
import com.example.vibecoder.entities.actions.User;
import com.example.vibecoder.repositories.MissionRepository;
import com.example.vibecoder.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl( UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    public User registerUser(User user)
    {
        return userRepository.save(user);
    }


}

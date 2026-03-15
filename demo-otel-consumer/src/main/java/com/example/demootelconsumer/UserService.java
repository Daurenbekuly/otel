package com.example.demootelconsumer;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserRepository.User getUser(Long id) {
        return userRepository.findUser(id);
    }
}

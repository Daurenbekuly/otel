package com.example.demootel;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserRepository.User getUser(Long id) {
        boolean exists = userRepository.isBankUser(id);
        if (exists) {
            return userRepository.findUser(id);
        } else {
            throw new RuntimeException("BankUser not exists with id: " + id);
        }
    }
}

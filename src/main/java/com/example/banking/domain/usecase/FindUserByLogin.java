package com.example.banking.domain.usecase;

import com.example.banking.domain.model.User;
import com.example.banking.domain.port.UserRepository;
import java.util.Optional;

public class FindUserByLogin {

    private final UserRepository userRepository;

    public FindUserByLogin(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }
}
package com.example.banking.domain.port;

import com.example.banking.domain.model.User;
import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findByLogin(String login);

    boolean existsByLogin(String login);
}
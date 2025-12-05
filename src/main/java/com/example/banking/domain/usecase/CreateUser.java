package com.example.banking.domain.usecase;

import com.example.banking.domain.exception.UserAlreadyExistsException;
import com.example.banking.domain.model.User;
import com.example.banking.domain.port.UserRepository;
import de.huxhorn.sulky.ulid.ULID;

public class CreateUser {

    private final UserRepository userRepository;
    private final ULID ulidGenerator = new ULID();

    public CreateUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(String login, String password, String clientId) {

        // Vérifier que le login n'existe pas déjà
        if (userRepository.existsByLogin(login)) {
            throw new UserAlreadyExistsException(login);
        }

        // Générer l'ID
        String id = ulidGenerator.nextULID();

        // Créer et sauvegarder l'utilisateur
        User user = new User(id, login, password, clientId);
        return userRepository.save(user);
    }
}
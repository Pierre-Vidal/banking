package com.example.banking.infrastructure.driven.jpa.user;

import com.example.banking.domain.model.User;
import com.example.banking.infrastructure.driven.jpa.user.UserEntity;

public class UserEntityMapper {

    public static User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        return new User(
                entity.getId(),
                entity.getLogin(),
                entity.getPassword(),
                entity.getClientId()
        );
    }

    public static UserEntity toEntity(User user) {
        if (user == null) {
            return null;
        }
        return new UserEntity(
                user.id(),
                user.login(),
                user.password(),
                user.clientId()
        );
    }
}
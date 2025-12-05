package com.example.banking.infrastructure.driven.jpa.user;

import com.example.banking.infrastructure.driven.jpa.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity, String> {

    Optional<UserEntity> findByLogin(String login);

    boolean existsByLogin(String login);
}

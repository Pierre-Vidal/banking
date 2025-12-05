package com.example.banking.infrastructure.driven.jpa.user;

import com.example.banking.domain.model.User;
import com.example.banking.domain.port.UserRepository;
import com.example.banking.infrastructure.driven.jpa.user.UserEntity;
import com.example.banking.infrastructure.driven.jpa.user.UserEntityMapper;
import com.example.banking.infrastructure.driven.jpa.user.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpaRepository;

    public JpaUserRepositoryAdapter(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = UserEntityMapper.toEntity(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        return UserEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return jpaRepository.findByLogin(login)
                .map(UserEntityMapper::toDomain);
    }

    @Override
    public boolean existsByLogin(String login) {
        return jpaRepository.existsByLogin(login);
    }
}
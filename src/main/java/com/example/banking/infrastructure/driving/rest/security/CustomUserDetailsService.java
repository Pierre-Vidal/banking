package com.example.banking.infrastructure.driving.rest.security;

import com.example.banking.domain.model.User;
import com.example.banking.domain.usecase.FindUserByLogin;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Service pour charger les utilisateurs depuis la base de données.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final FindUserByLogin findUserByLogin;

    public CustomUserDetailsService(FindUserByLogin findUserByLogin) {
        this.findUserByLogin = findUserByLogin;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        User user = findUserByLogin.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + login));

        return new UserPrincipal(user.login(), user.clientId(), user.password());
    }
}
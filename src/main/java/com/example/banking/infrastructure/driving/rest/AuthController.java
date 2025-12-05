package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.exception.UserAlreadyExistsException;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.User;
import com.example.banking.domain.usecase.CreateClient;
import com.example.banking.domain.usecase.CreateUser;
import com.example.banking.domain.usecase.FindUserByLogin;
import com.example.banking.infrastructure.driving.rest.dto.AuthResponse;
import com.example.banking.infrastructure.driving.rest.dto.LoginRequest;
import com.example.banking.infrastructure.driving.rest.dto.RegisterRequest;
import com.example.banking.infrastructure.driving.rest.security.JwtTokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "API d'inscription et de connexion")
public class AuthController {

    private final CreateUser createUser;
    private final CreateClient createClient;
    private final FindUserByLogin findUserByLogin;
    private final JwtTokenService jwtTokenService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            CreateUser createUser,
            CreateClient createClient,
            FindUserByLogin findUserByLogin,
            JwtTokenService jwtTokenService,
            PasswordEncoder passwordEncoder) {
        this.createUser = createUser;
        this.createClient = createClient;
        this.findUserByLogin = findUserByLogin;
        this.jwtTokenService = jwtTokenService;
        this.passwordEncoder = passwordEncoder;
    }

    @Operation(
            summary = "Créer un compte utilisateur",
            description = "Inscrit un nouvel utilisateur et crée automatiquement un client associé"
    )
    @ApiResponse(responseCode = "201", description = "Utilisateur créé avec succès")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "409", description = "Login déjà utilisé")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {

        // 1. Créer le client d'abord
        Client client = createClient.save(request.firstName(), request.lastName());

        // 2. Hasher le mot de passe
        String hashedPassword = passwordEncoder.encode(request.password());

        // 3. Créer l'utilisateur avec le clientId
        User user = createUser.save(request.login(), hashedPassword, client.id());

        // 4. Générer le token JWT
        String token = jwtTokenService.generateToken(user.login(), user.clientId());

        return new AuthResponse(token, user.login(), user.clientId());
    }

    @Operation(
            summary = "Se connecter",
            description = "Authentifie un utilisateur et retourne un token JWT"
    )
    @ApiResponse(responseCode = "200", description = "Connexion réussie")
    @ApiResponse(responseCode = "401", description = "Identifiants invalides")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {

        // 1. Récupérer l'utilisateur
        User user = findUserByLogin.findByLogin(request.login())
                .orElseThrow(() -> new RuntimeException("Identifiants invalides"));

        // 2. Vérifier le mot de passe
        if (!passwordEncoder.matches(request.password(), user.password())) {
            throw new RuntimeException("Identifiants invalides");
        }

        // 3. Générer le token JWT
        String token = jwtTokenService.generateToken(user.login(), user.clientId());

        return ResponseEntity.ok(new AuthResponse(token, user.login(), user.clientId()));
    }
}
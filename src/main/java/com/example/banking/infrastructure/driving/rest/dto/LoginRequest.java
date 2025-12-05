package com.example.banking.infrastructure.driving.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;



@Schema(description = "Requête pour se connecter")
public record LoginRequest(

        @Schema(description = "Login de l'utilisateur", example = "pierre.dupont")
        @NotBlank(message = "Le login ne peut pas être vide")
        String login,

        @Schema(description = "Mot de passe", example = "MySecurePassword123!")
        @NotBlank(message = "Le mot de passe ne peut pas être vide")
        String password
) {}
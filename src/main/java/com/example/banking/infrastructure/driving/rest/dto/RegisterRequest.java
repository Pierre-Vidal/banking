package com.example.banking.infrastructure.driving.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Requête pour créer un nouveau compte utilisateur")
public record RegisterRequest(

        @Schema(description = "Login de l'utilisateur", example = "pierre.dupont")
        @NotBlank(message = "Le login ne peut pas être vide")
        @Size(min = 3, max = 50, message = "Le login doit contenir entre 3 et 50 caractères")
        String login,

        @Schema(description = "Mot de passe", example = "MySecurePassword123!")
        @NotBlank(message = "Le mot de passe ne peut pas être vide")
        @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
        String password,

        @Schema(description = "Prénom du client", example = "Pierre")
        @NotBlank(message = "Le prénom ne peut pas être vide")
        String firstName,

        @Schema(description = "Nom du client", example = "Dupont")
        @NotBlank(message = "Le nom ne peut pas être vide")
        String lastName
) {}
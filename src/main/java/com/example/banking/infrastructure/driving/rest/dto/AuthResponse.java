package com.example.banking.infrastructure.driving.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Réponse contenant le token JWT")
public record AuthResponse(

        @Schema(description = "Token JWT", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
        String token,

        @Schema(description = "Login de l'utilisateur", example = "pierre.dupont")
        String login,

        @Schema(description = "ID du client associé", example = "01HQXXX123456789ABCDEFGHJ")
        String clientId
) {}
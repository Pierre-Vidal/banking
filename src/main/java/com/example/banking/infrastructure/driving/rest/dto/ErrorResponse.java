package com.example.banking.infrastructure.driving.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Réponse d'erreur standard de l'API")
public record ErrorResponse(

        @Schema(description = "Horodatage de l'erreur", example = "2025-11-25T15:30:00")
        LocalDateTime timestamp,

        @Schema(description = "Code de statut HTTP", example = "400")
        int status,

        @Schema(description = "Type d'erreur", example = "Erreur de validation")
        String error,

        @Schema(description = "Message d'erreur détaillé", example = "Un client avec ce prénom et nom existe déjà")
        String message,

        @Schema(description = "Détails des erreurs par champ (validation uniquement)")
        Map<String, String> errors
) {}
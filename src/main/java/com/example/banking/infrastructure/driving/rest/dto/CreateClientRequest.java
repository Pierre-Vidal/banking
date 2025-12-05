package com.example.banking.infrastructure.driving.rest.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

public record CreateClientRequest(

        @Schema(description = "Prénom du client", example = "Pierre")
        @NotBlank(message = "Le prénom ne peut pas être vide")
        @Size(min = 2, max = 50, message = "Le prénom doit contenir entre 2 et 50 caractères")
        String firstName,

        @Schema(description = "Nom de famille du client", example = "Vidal")
        @NotBlank(message = "Le nom de famille ne peut pas être vide")
        @Size(min = 2, max = 50, message = "Le nom de famille doit contenir entre 2 et 50 caractères")
        String lastName
) {}
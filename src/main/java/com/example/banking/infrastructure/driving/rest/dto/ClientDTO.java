package com.example.banking.infrastructure.driving.rest.dto;
import io.swagger.v3.oas.annotations.media.Schema;

public record ClientDTO(

        @Schema(
                description = "Identifiant unique du client (ULID)",
                example = "01HQXXX123456789ABCDEFGHJ"
        )
        String id,

        @Schema(
                description = "Prénom du client",
                example = "Pierre"
        )
        String firstName,

        @Schema(
                description = "Nom de famille du client",
                example = "Vidal"
        )
        String lastName
) {}

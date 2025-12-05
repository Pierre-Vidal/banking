package com.example.banking.infrastructure.driving.rest.dto;

import com.example.banking.domain.model.AccountType;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Représentation d'un compte bancaire")
public record AccountDTO(

        @Schema(description = "Identifiant unique du compte (ULID)", example = "01HQXXX123456789ABCDEFGHJ")
        String id,

        @Schema(description = "Nom du compte", example = "Compte Courant Principal")
        String name,

        @Schema(description = "Identifiant du client propriétaire", example = "01HQYYY987654321ZYXWVUTSRQ")
        String clientId,

        @Schema(description = "Type de compte", example = "COURANT")
        AccountType accountType,

        @Schema(description = "Solde du compte", example = "1500.50")
        double balance
) {}
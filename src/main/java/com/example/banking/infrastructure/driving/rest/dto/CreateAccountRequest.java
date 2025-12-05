package com.example.banking.infrastructure.driving.rest.dto;

import com.example.banking.domain.model.AccountType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Requête pour créer un nouveau compte")
public record CreateAccountRequest(

        @Schema(description = "Nom du compte", example = "Compte Courant Principal")
        @NotBlank(message = "Le nom du compte ne peut pas être vide")
        String name,

        @Schema(description = "Identifiant du client propriétaire", example = "01HQYYY987654321ZYXWVUTSRQ")
        @NotBlank(message = "L'identifiant du client ne peut pas être vide")
        String clientId,

        @Schema(description = "Type de compte", example = "COURANT")
        @NotNull(message = "Le type de compte ne peut pas être vide")
        AccountType accountType,

        @Schema(description = "Solde initial du compte", example = "1000.00")
        @NotNull(message = "Le solde initial ne peut pas être vide")
        Double initialBalance
) {}

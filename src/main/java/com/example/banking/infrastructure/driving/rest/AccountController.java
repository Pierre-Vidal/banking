package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.model.Account;
import com.example.banking.domain.usecase.CreateAccount;
import com.example.banking.domain.usecase.ListAccountsByClientId;
import com.example.banking.infrastructure.driving.rest.dto.AccountDTO;
import com.example.banking.infrastructure.driving.rest.dto.CreateAccountRequest;
import com.example.banking.infrastructure.driving.rest.dto.ErrorResponse;
import com.example.banking.infrastructure.driving.rest.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/accounts")
@Tag(name = "Accounts", description = "API de gestion des comptes bancaires")
public class AccountController {

    private final CreateAccount createAccount;
    private final ListAccountsByClientId listAccountsByClientId;

    public AccountController(CreateAccount createAccount, ListAccountsByClientId listAccountsByClientId) {
        this.createAccount = createAccount;
        this.listAccountsByClientId = listAccountsByClientId;
    }

    @Operation(
            summary = "Créer un nouveau compte",
            description = "Crée un compte bancaire pour le client de l'utilisateur connecté"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Compte créé avec succès",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AccountDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données de requête invalides",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Non authentifié",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountDTO createAccount(
            @Valid @RequestBody CreateAccountRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {

        // Récupérer le clientId depuis le token JWT
        String clientId = principal.getClientId();

        Account account = createAccount.save(
                request.name(),
                clientId,  // ← Utilise le clientId du token, pas celui de la requête
                request.accountType(),
                request.initialBalance()
        );
        return toDTO(account);
    }

    @Operation(
            summary = "Lister mes comptes",
            description = "Récupère tous les comptes bancaires du client de l'utilisateur connecté"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des comptes récupérée avec succès"
    )
    @GetMapping
    public List<AccountDTO> getMyAccounts(@AuthenticationPrincipal UserPrincipal principal) {

        // Récupérer le clientId depuis le token JWT
        String clientId = principal.getClientId();

        List<Account> accounts = listAccountsByClientId.findByClientId(clientId);
        return toDTOList(accounts);
    }

    private AccountDTO toDTO(Account account) {
        return new AccountDTO(
                account.id(),
                account.name(),
                account.clientId(),
                account.accountType(),
                account.balance()
        );
    }

    private List<AccountDTO> toDTOList(List<Account> accounts) {
        return accounts.stream()
                .map(this::toDTO)
                .toList();
    }
}
package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.usecase.CreateClient;
import com.example.banking.domain.usecase.ListClients;
import com.example.banking.infrastructure.driving.rest.dto.ClientDTO;
import com.example.banking.infrastructure.driving.rest.dto.CreateClientRequest;
import com.example.banking.infrastructure.driving.rest.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/clients")
@Tag(name = "Clients", description = "API de gestion des clients")
public class ClientController {

    private final ListClients listClients;
    private final CreateClient createClient;

    public ClientController(ListClients listClients, CreateClient createClient) {

        this.listClients = listClients;
        this.createClient = createClient;

    }

    @Operation(
            summary = "Lister tous les clients",
            description = "Récupère la liste complète de tous les clients enregistrés"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des clients récupérée avec succès"
    )
    @GetMapping
    public List<ClientDTO> getAllClients() {
        List<Client> clients = listClients.findAll();
        return clients.stream()
                .map(this::toDTO)
                .toList();
    }





    @Operation(
            summary = "Créer un nouveau client",
            description = "Crée un nouveau client avec un identifiant ULID généré automatiquement"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Client créé avec succès",
                    content = @Content(schema = @Schema(implementation = ClientDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données de requête invalides (validation échouée)",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )

            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Un client avec ce prénom et nom existe déjà",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO createClient(@Valid @RequestBody CreateClientRequest request) {
        Client client = createClient.save(
                request.firstName(),
                request.lastName()
        );
        return toDTO(client);
    }


    private ClientDTO toDTO(Client client) {
        return new ClientDTO(
                client.id(),
                client.firstName(),
                client.lastName()
        );
    }


}

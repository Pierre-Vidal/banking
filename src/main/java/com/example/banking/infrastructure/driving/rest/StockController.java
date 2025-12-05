package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.exception.StockAlreadyExistsException;
import com.example.banking.domain.exception.StockNotFoundException;
import com.example.banking.domain.model.Stock;
import com.example.banking.domain.usecase.CreateStock;
import com.example.banking.domain.usecase.ListStocks;
import com.example.banking.domain.usecase.UpdateStock;
import com.example.banking.infrastructure.driving.rest.dto.CreateStockRequest;
import com.example.banking.infrastructure.driving.rest.dto.StockDTO;
import com.example.banking.infrastructure.driving.rest.dto.UpdateStockRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@Tag(name = "Stocks", description = "API de gestion des cours de bourse")
public class StockController {

    private final ListStocks listStocks;
    private final CreateStock createStock;
    private final UpdateStock updateStock;

    public StockController(
            ListStocks listStocks,
            CreateStock createStock,
            UpdateStock updateStock) {
        this.listStocks = listStocks;
        this.createStock = createStock;
        this.updateStock = updateStock;
    }

    @Operation(
            summary = "Lister toutes les actions",
            description = "Récupère la liste de toutes les actions disponibles"
    )
    @ApiResponse(responseCode = "200", description = "Liste des actions récupérée avec succès")
    @GetMapping
    public List<StockDTO> getAllStocks() {
        return listStocks.findAll().stream()
                .map(StockDTO::fromDomain)
                .toList();
    }

    @Operation(
            summary = "Créer une action",
            description = "Ajoute une nouvelle action avec son nom, code et prix"
    )
    @ApiResponse(responseCode = "201", description = "Action créée avec succès")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "409", description = "Code déjà utilisé")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockDTO createStock(@Valid @RequestBody CreateStockRequest request) {
        Stock stock = createStock.save(request.name(), request.code(), request.price());
        return StockDTO.fromDomain(stock);
    }

    @Operation(
            summary = "Mettre à jour une action",
            description = "Modifie les informations d'une action existante"
    )
    @ApiResponse(responseCode = "200", description = "Action mise à jour avec succès")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Action non trouvée")
    @PutMapping("/{id}")
    public StockDTO updateStock(
            @PathVariable String id,
            @Valid @RequestBody UpdateStockRequest request) {
        Stock stock = updateStock.update(id, request.name(), request.code(), request.price());
        return StockDTO.fromDomain(stock);
    }
}

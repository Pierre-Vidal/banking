package com.example.banking.infrastructure.driving.web;

import com.example.banking.domain.exception.ClientAlreadyExistsException;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.usecase.CreateClient;
import com.example.banking.domain.usecase.ListClients;
import com.example.banking.infrastructure.driving.rest.security.UserPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class PageController {

    private final ListClients listClients;
    private final CreateClient createClient;

    public PageController(ListClients listClients, CreateClient createClient) {
        this.listClients = listClients;
        this.createClient = createClient;
    }

    /**
     * Page d'accueil : Liste des clients (nécessite authentification)
     */
    @GetMapping("/")
    public String index(Model model, @AuthenticationPrincipal UserPrincipal principal) {

        // Si pas authentifié, rediriger vers login
        if (principal == null) {
            return "redirect:/login";
        }

        List<Client> clients = listClients.findAll();
        model.addAttribute("clients", clients);
        return "index";
    }

    /**
     * Créer un client (soumission du formulaire)
     */
    @PostMapping("/clients/create")
    public String createClient(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @AuthenticationPrincipal UserPrincipal principal,
            RedirectAttributes redirectAttributes) {

        // Si pas authentifié, rediriger vers login
        if (principal == null) {
            return "redirect:/login";
        }

        try {
            if (firstName == null || firstName.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("errorMessage", "Le prénom ne peut pas être vide");
                return "redirect:/";
            }

            if (lastName == null || lastName.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("errorMessage", "Le nom ne peut pas être vide");
                return "redirect:/";
            }

            createClient.save(firstName.trim(), lastName.trim());

            redirectAttributes.addFlashAttribute("successMessage",
                    "Client " + firstName + " " + lastName + " créé avec succès !");

        } catch (ClientAlreadyExistsException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Erreur lors de la création du client : " + e.getMessage());
        }

        return "redirect:/";
    }

    /**
     * Page détail : Comptes d'un client (nécessite authentification)
     */
    @GetMapping("/clients/{id}")
    public String accounts(@PathVariable String id, Model model, @AuthenticationPrincipal UserPrincipal principal) {

        // Si pas authentifié, rediriger vers login
        if (principal == null) {
            return "redirect:/login";
        }

        model.addAttribute("clientId", id);
        return "accounts";
    }

    /**
     * Page de connexion
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * Page d'inscription
     */
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    /**
     * Page des cours de bourse (nécessite authentification)
     */
    @GetMapping("/stocks")
    public String stocks(@AuthenticationPrincipal UserPrincipal principal) {
        // Si pas authentifié, rediriger vers login
        if (principal == null) {
            return "redirect:/login";
        }
        return "stocks";
    }
}
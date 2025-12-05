package com.example.banking.infrastructure.driven.jpa.user;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @Column(name = "id", length = 26, nullable = false)
    private String id;

    @Column(name = "login", length = 50, nullable = false, unique = true)
    private String login;

    @Column(name = "password", length = 255, nullable = false)
    private String password;

    @Column(name = "client_id", length = 26, nullable = false)
    private String clientId;

    // Constructeur par défaut (obligatoire pour JPA)
    protected UserEntity() {
    }

    // Constructeur avec tous les champs
    public UserEntity(String id, String login, String password, String clientId) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.clientId = clientId;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getClientId() {
        return clientId;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
}
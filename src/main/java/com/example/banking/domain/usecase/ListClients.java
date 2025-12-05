package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.ClientRepository;
import java.util.List;

public class ListClients {

    private final ClientRepository clientRepository;

    public ListClients(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }
}

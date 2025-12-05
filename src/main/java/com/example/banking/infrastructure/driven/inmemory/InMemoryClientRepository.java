package com.example.banking.infrastructure.driven.inmemory;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.ClientRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryClientRepository  implements ClientRepository {

    private final Map<String, Client> clients = new ConcurrentHashMap<>();

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(clients.values());
    }

    @Override
    public Client save(Client client) {
        clients.put(client.id(),  client);
        return client;
    }

    @Override
    public boolean existsBy(String firstName, String lastName){
        return clients.values().stream().anyMatch(client ->
                        client.firstName().equals(firstName) &&
                                client.lastName().equals(lastName)
                );
    }

    @Override
    public Optional<Client> findById(String id) {
        return Optional.ofNullable(clients.get(id));
    }


}

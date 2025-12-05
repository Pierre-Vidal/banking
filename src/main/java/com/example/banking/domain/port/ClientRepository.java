package com.example.banking.domain.port;
import com.example.banking.domain.model.Client;
import java.util.List;
import java.util.Optional;

public interface  ClientRepository {

    List<Client> findAll();

    Client save(Client client);

    boolean existsBy(String firstName, String lastName);

    Optional<Client> findById(String id);
}

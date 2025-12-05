package com.example.banking.domain.usecase;

import com.example.banking.domain.port.ClientRepository;
import com.example.banking.domain.model.Client;
import com.example.banking.domain.exception.ClientAlreadyExistsException;

import de.huxhorn.sulky.ulid.ULID;

import static org.springframework.util.StringUtils.capitalize;

public class CreateClient {

    private final ClientRepository clientRepository;
    private final ULID ulidGenerator = new ULID();

    public CreateClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client save(String firstName, String lastName) {

        if (clientRepository.existsBy(firstName, lastName)) {
            throw new ClientAlreadyExistsException(capitalize(firstName.toLowerCase()), capitalize(lastName.toLowerCase()));
        }

        String id = ulidGenerator.nextULID();

        Client client = new  Client(id, firstName, lastName);
        return clientRepository.save(client);
    }
}

package com.example.banking.infrastructure.application.config;

import com.example.banking.domain.port.AccountRepository;
import com.example.banking.domain.port.ClientRepository;
import com.example.banking.domain.port.StockRepository;
import com.example.banking.domain.port.UserRepository;
import com.example.banking.domain.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    @Bean
    public ListClients listClients(ClientRepository clientRepository){
        return new ListClients(clientRepository);
    }

    @Bean
    public CreateClient createClient(ClientRepository clientRepository){
        return new CreateClient(clientRepository);
    }

    @Bean
    public CreateAccount createAccount(AccountRepository accountRepository, ClientRepository clientRepository) {
        return new CreateAccount(accountRepository, clientRepository);
    }

    @Bean
    public ListAccountsByClientId listAccountsByClientId(AccountRepository accountRepository) {
        return new ListAccountsByClientId(accountRepository);
    }

    @Bean
    public CreateUser createUser(UserRepository userRepository) {
        return new CreateUser(userRepository);
    }

    @Bean
    public FindUserByLogin findUserByLogin(UserRepository userRepository) {
        return new FindUserByLogin(userRepository);
    }

    @Bean
    public ListStocks listStocks(StockRepository stockRepository) {
        return new ListStocks(stockRepository);
    }

    @Bean
    public CreateStock createStock(StockRepository stockRepository) {
        return new CreateStock(stockRepository);
    }

    @Bean
    public UpdateStock updateStock(StockRepository stockRepository) {
        return new UpdateStock(stockRepository);
    }

}


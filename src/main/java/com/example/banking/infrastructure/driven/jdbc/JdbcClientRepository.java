package com.example.banking.infrastructure.driven.jdbc;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.port.ClientRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.springframework.util.StringUtils.capitalize;

@Repository
@Primary
public class JdbcClientRepository implements ClientRepository {

    private final JdbcTemplate jdbcTemplate;

    // Mapper pour convertir une ligne SQL en objet Client
    private final RowMapper<Client> clientRowMapper = new ClientRowMapper();

    public JdbcClientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Client> findAll() {
        String sql = "SELECT id, first_name, last_name FROM clients";
        return jdbcTemplate.query(sql, clientRowMapper);
    }

    @Override
    public Client save(Client client) {
        String sql = "INSERT INTO clients (id, first_name, last_name) VALUES (?, ?, ?) " +
                "ON CONFLICT (id) DO UPDATE SET first_name = ?, last_name = ?";

        String normalizedFirstName = capitalize(client.firstName().toLowerCase());
        String normalizedLastName = capitalize(client.lastName().toLowerCase());

        jdbcTemplate.update(sql,
                client.id(),
                normalizedFirstName,
                normalizedLastName,
                normalizedFirstName,
                normalizedLastName
        );

        return client;
    }

    @Override
    public boolean existsBy(String firstName, String lastName) {
        String sql = "SELECT COUNT(*) FROM clients WHERE LOWER(first_name) = LOWER(?) AND LOWER(last_name) = LOWER(?)";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, firstName, lastName);
        return count != null && count > 0;
    }

    @Override
    public Optional<Client> findById(String id) {
        String sql = "SELECT id, first_name, last_name FROM clients WHERE id = ?";

        try {
            Client client = jdbcTemplate.queryForObject(sql, clientRowMapper, id);
            return Optional.ofNullable(client);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    /**
     * RowMapper pour convertir une ligne de résultat SQL en Client.
     */
    private static class ClientRowMapper implements RowMapper<Client> {
        @Override
        public Client mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Client(
                    rs.getString("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name")
            );
        }
    }
}
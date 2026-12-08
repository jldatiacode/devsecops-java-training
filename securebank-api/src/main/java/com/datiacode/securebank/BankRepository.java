package com.datiacode.securebank;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class BankRepository {
    private final JdbcTemplate jdbc;

    public BankRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Solo devolvemos los campos necesarios; no exponemos internal_note.
    public List<Customer> customers() {
        return jdbc.query("SELECT id, name, email FROM customers ORDER BY id",
                (rs, row) -> new Customer(rs.getLong("id"), rs.getString("name"), rs.getString("email")));
    }

    // JdbcTemplate utiliza parámetros enlazados, no concatenación de SQL.
    public List<Customer> search(String name) {
        return jdbc.query("SELECT id, name, email FROM customers WHERE name = ? ORDER BY id",
                (rs, row) -> new Customer(rs.getLong("id"), rs.getString("name"), rs.getString("email")), name);
    }

    public void create(String name, String email) {
        jdbc.update("INSERT INTO customers(name, email) VALUES (?, ?)", name, email);
    }

    public record Customer(long id, String name, String email) {}
}

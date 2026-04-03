package com.example.databasepartition.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FunctionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void save(String name, boolean active) {
        if (active) {
            jdbcTemplate.update(
                    "INSERT INTO user_active(name) VALUES (?)", name
            );
        } else {
            jdbcTemplate.update(
                    "INSERT INTO user_inactive(name) VALUES (?)", name
            );
        }
    }
}
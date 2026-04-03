package com.example.databasepartition.repository;

import com.example.databasepartition.model.UserFull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class VerticalRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void save(UserFull user) {

        jdbcTemplate.update(
                "INSERT INTO user_basic(name) VALUES (?)",
                user.getName()
        );

        Integer id = jdbcTemplate.queryForObject(
                "SELECT TOP 1 id FROM user_basic ORDER BY id DESC",
                Integer.class
        );

        jdbcTemplate.update(
                "INSERT INTO user_detail(user_id, address, phone) VALUES (?,?,?)",
                id, user.getAddress(), user.getPhone()
        );
    }
}
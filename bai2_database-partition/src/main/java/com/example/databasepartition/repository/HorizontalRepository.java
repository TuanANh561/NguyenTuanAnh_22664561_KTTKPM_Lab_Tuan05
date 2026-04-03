package com.example.databasepartition.repository;


import com.example.databasepartition.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HorizontalRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void save(User user) {
        if ("male".equalsIgnoreCase(user.getGender())) {
            jdbcTemplate.update(
                    "INSERT INTO user_male(name, gender) VALUES (?,?)",
                    user.getName(), user.getGender()
            );
        } else {
            jdbcTemplate.update(
                    "INSERT INTO user_female(name, gender) VALUES (?,?)",
                    user.getName(), user.getGender()
            );
        }
    }
}
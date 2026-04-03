package com.example.databasepartition.controller;

import com.example.databasepartition.model.User;
import com.example.databasepartition.repository.HorizontalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/horizontal")
public class HorizontalController {

    @Autowired
    private HorizontalRepository repo;

    @PostMapping
    public String add(@RequestBody User user) {
        repo.save(user);
        return "OK";
    }
}
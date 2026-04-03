package com.example.databasepartition.controller;

import com.example.databasepartition.model.UserFull;
import com.example.databasepartition.repository.VerticalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vertical")
public class VerticalController {

    @Autowired
    private VerticalRepository repo;

    @PostMapping
    public String add(@RequestBody UserFull user) {
        repo.save(user);
        return "OK";
    }
}
package com.example.databasepartition.controller;

import com.example.databasepartition.repository.FunctionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/function")
public class FunctionController {

    @Autowired
    private FunctionRepository repo;

    @PostMapping
    public String add(@RequestParam String name,
                      @RequestParam boolean active) {
        repo.save(name, active);
        return "OK";
    }
}
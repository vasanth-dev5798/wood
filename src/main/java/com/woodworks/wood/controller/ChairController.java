package com.woodworks.wood.controller;

import com.woodworks.wood.entity.Chair;
import com.woodworks.wood.service.ChairService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

  
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/chairs")
public class ChairController {

    @Autowired
    private ChairService chairService;

    @GetMapping("/all")
    public List<Chair> getAllChairs() {
        // Logic to retrieve all chairs from the service layer
        return chairService.getAllChairs();
    }

    @GetMapping("/search/{id}")
    public Chair getChairById(@PathVariable String id) {
        // Logic to retrieve a specific chair by ID from the service layer
        return chairService.getChairById(Integer.parseInt(id));
    }

    @PostMapping("/createChair")
    public Chair postMethodName(@RequestBody Chair entity) {
        //TODO: process POST request
        return chairService.saveChair(entity);
    } 
    
}
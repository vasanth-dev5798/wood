package com.woodworks.wood.controller;

import com.woodworks.wood.entity.WoodTable;
import com.woodworks.wood.service.WoodTableService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

  

@RestController
@RequestMapping("/api/woodtables")
public class WoodTableController {

    @Autowired
    private WoodTableService woodTableService;

    @GetMapping("/all")
    public List<WoodTable> getAllWoodTables() {
        // Logic to retrieve all wood tables from the service layer
        return woodTableService.getAllWoodTables();
    }

    @GetMapping("/search/{id}")
    public WoodTable getWoodTableById(@PathVariable String id) {
        // Logic to retrieve a specific wood table by ID from the service layer
        return woodTableService.getWoodTableById(Integer.parseInt(id));
    }

    @PostMapping("/createWoodTable")
    public WoodTable postMethodName(@RequestBody WoodTable entity) {
        //TODO: process POST request
        return woodTableService.saveWoodTable(entity);
    } 
    
}
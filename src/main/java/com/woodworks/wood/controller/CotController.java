package com.woodworks.wood.controller;

import com.woodworks.wood.entity.Cot;
import com.woodworks.wood.service.CotService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

  

@RestController
@RequestMapping("/api/cots")
public class CotController {

    @Autowired
    private CotService cotService;

    @GetMapping("/all")
    public List<Cot> getAllCots() {
        // Logic to retrieve all cots from the service layer
        return cotService.getAllCots();
    }

    @GetMapping("/search/{id}")
    public Cot getCotById(@PathVariable String id) {
        // Logic to retrieve a specific cot by ID from the service layer
        return cotService.getCotById(Integer.parseInt(id));
    }

    @PostMapping("/createCot")
    public Cot postMethodName(@RequestBody Cot entity) {
        //TODO: process POST request
        return cotService.saveCot(entity);
    } 
    
}
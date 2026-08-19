package com.woodworks.wood.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.woodworks.wood.entity.WoodTable;
import com.woodworks.wood.respository.WoodTableRepository;
import com.woodworks.wood.service.WoodTableService;

@Service
public class WoodTableServiceImpl implements WoodTableService {


    @Autowired
    private WoodTableRepository woodTableRepository;
    
    @Override
    public List<WoodTable> getAllWoodTables() {

        return woodTableRepository.findAll();
    }

    @Override
    public WoodTable getWoodTableById(int id) {
        return woodTableRepository.findById(id).orElse(null);
    }

    @Override
    public WoodTable saveWoodTable(WoodTable woodTable) {
        return woodTableRepository.save(woodTable);
    }

}
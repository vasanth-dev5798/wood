package com.woodworks.wood.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.woodworks.wood.entity.WoodTable;

@Component
public interface WoodTableService {

   List<WoodTable> getAllWoodTables();

   WoodTable getWoodTableById(int id);

   WoodTable saveWoodTable(WoodTable woodTable);
    
}

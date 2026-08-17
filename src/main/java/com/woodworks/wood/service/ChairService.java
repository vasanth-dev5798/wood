package com.woodworks.wood.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.woodworks.wood.entity.Chair;

@Component
public interface ChairService {

   List<Chair> getAllChairs();

   Chair getChairById(int id);

   Chair saveChair(Chair chair);
    
}

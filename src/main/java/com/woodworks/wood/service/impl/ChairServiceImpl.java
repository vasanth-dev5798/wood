package com.woodworks.wood.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.woodworks.wood.entity.Chair;
import com.woodworks.wood.respository.ChairRepository;
import com.woodworks.wood.service.ChairService;

@Service
public class ChairServiceImpl implements ChairService {


    @Autowired
    private ChairRepository chairRepository;
    
    @Override
    public List<Chair> getAllChairs() {

        return chairRepository.findAll();
    }

    @Override
    public Chair getChairById(int id) {
        return chairRepository.findById(id).orElse(null);
    }

    @Override
    public Chair saveChair(Chair chair) {
        return chairRepository.save(chair);
    }
}
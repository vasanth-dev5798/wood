package com.woodworks.wood.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.woodworks.wood.entity.Cot;
import com.woodworks.wood.respository.CotRepository;
import com.woodworks.wood.service.CotService;

@Service
public class CotServiceImpl implements CotService {


    @Autowired
    private CotRepository cotRepository;
    
    @Override
    public List<Cot> getAllCots() {

        return cotRepository.findAll();
    }

    @Override
    public Cot getCotById(int id) {
        return cotRepository.findById(id).orElse(null);
    }

    @Override
    public Cot saveCot(Cot cot) {
        return cotRepository.save(cot);
    }

}
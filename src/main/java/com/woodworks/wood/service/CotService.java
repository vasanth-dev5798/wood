package com.woodworks.wood.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.woodworks.wood.entity.Cot;

@Component
public interface CotService {

   List<Cot> getAllCots();

   Cot getCotById(int id);

   Cot saveCot(Cot cot);
    
}

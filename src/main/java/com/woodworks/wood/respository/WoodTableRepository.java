package com.woodworks.wood.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.woodworks.wood.entity.WoodTable;

@Repository
public interface WoodTableRepository extends JpaRepository<WoodTable, Integer> {
    
}

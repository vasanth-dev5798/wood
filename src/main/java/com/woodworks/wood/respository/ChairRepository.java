package com.woodworks.wood.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.woodworks.wood.entity.Chair;

@Repository
public interface ChairRepository extends JpaRepository<Chair, Integer> {
    
}

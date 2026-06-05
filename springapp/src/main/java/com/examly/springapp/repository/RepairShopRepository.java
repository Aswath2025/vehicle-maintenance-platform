package com.examly.springapp.repository;

import com.examly.springapp.model.RepairShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public
interface RepairShopRepository extends JpaRepository<RepairShop, Long> {
    List<RepairShop> findByNameContainingIgnoreCase(String name);
}
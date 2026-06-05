package com.examly.springapp.service;

import com.examly.springapp.model.RepairShop;
import com.examly.springapp.repository.RepairShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public
class RepairShopService {
    @Autowired
    private RepairShopRepository repairShopRepository;

    public RepairShop createRepairShop(RepairShop repairShop) {
        return repairShopRepository.save(repairShop);
    }

    public List<RepairShop> getAllRepairShops() {
        return repairShopRepository.findAll();
    }

    public Optional<RepairShop> getRepairShopById(Long id) {
        return repairShopRepository.findById(id);
    }

    public List<RepairShop> searchRepairShopsByName(String name) {
        return repairShopRepository.findByNameContainingIgnoreCase(name);
    }

    public RepairShop updateRepairShop(Long id, RepairShop repairShopDetails) {
        RepairShop repairShop = getRepairShopById(id).orElseThrow();
        repairShop.setName(repairShopDetails.getName());
        repairShop.setAddress(repairShopDetails.getAddress());
        repairShop.setPhone(repairShopDetails.getPhone());
        repairShop.setEmail(repairShopDetails.getEmail());
        repairShop.setDescription(repairShopDetails.getDescription());
        repairShop.setRating(repairShopDetails.getRating());
        return repairShopRepository.save(repairShop);
    }

    public void deleteRepairShop(Long id) {
        RepairShop repairShop = getRepairShopById(id).orElseThrow();
        repairShopRepository.delete(repairShop);
    }
}
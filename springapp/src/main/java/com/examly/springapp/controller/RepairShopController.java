package com.examly.springapp.controller;

import com.examly.springapp.model.RepairShop;
import com.examly.springapp.service.RepairShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/repairshops")
public class RepairShopController {
    @Autowired
    private RepairShopService repairShopService;

    @PostMapping
    public RepairShop createRepairShop(@RequestBody RepairShop repairShop) {
        return repairShopService.createRepairShop(repairShop);
    }

    @GetMapping
    public List<RepairShop> getAllRepairShops() {
        return repairShopService.getAllRepairShops();
    }

    @GetMapping("/{id}")
    public RepairShop getRepairShopById(@PathVariable Long id) {
        return repairShopService.getRepairShopById(id).orElseThrow();
    }

    @GetMapping("/search")
    public List<RepairShop> searchRepairShopsByName(@RequestParam String name) {
        return repairShopService.searchRepairShopsByName(name);
    }

    @PutMapping("/{id}")
    public RepairShop updateRepairShop(@PathVariable Long id, @RequestBody RepairShop repairShop) {
        return repairShopService.updateRepairShop(id, repairShop);
    }

    @DeleteMapping("/{id}")
    public void deleteRepairShop(@PathVariable Long id) {
        repairShopService.deleteRepairShop(id);
    }
}
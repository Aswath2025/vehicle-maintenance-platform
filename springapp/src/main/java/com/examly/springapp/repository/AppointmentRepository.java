package com.examly.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Appointment;
import java.util.List;
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {    
    List<Appointment> findByUserId(Long userId);    
    List<Appointment> findByRepairShopId(Long repairShopId);    
    Page<Appointment> findByServiceRequested(String serviceRequested, Pageable pageable);}
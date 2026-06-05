package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> getAppointmentsByUser(Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    public List<Appointment> getAppointmentsByRepairShop(Long repairShopId) {
        return appointmentRepository.findByRepairShopId(repairShopId);
    }

    public Appointment updateAppointment(Long id, Appointment appointmentDetails) {
        Appointment appointment = getAppointmentById(id).orElseThrow();
        appointment.setAppointmentDate(appointmentDetails.getAppointmentDate());
        appointment.setServiceRequested(appointmentDetails.getServiceRequested());
        appointment.setStatus(appointmentDetails.getStatus());
        return appointmentRepository.save(appointment);
    }

    public void deleteAppointment(Long id) {
        Appointment appointment = getAppointmentById(id).orElseThrow();
        appointmentRepository.delete(appointment);
    }

    public Page<Appointment> getAppointmentsByServiceRequested(String serviceRequested, Pageable pageable) {
        return appointmentRepository.findByServiceRequested(serviceRequested, pageable);
    }

    public Page<Appointment> getAllAppointments(Pageable pageable) {
        return appointmentRepository.findAll(pageable);
    }
}

// package com.examly.springapp.service;

// import com.examly.springapp.model.Appointment;
// import com.examly.springapp.repository.AppointmentRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;
// import java.util.List;
// import java.util.Optional;

// @Service
// public
// class AppointmentService {
//     @Autowired
//     private AppointmentRepository appointmentRepository;

//     public Appointment createAppointment(Appointment appointment) {
//         return appointmentRepository.save(appointment);
//     }

//     public List<Appointment> getAllAppointments() {
//         return appointmentRepository.findAll();
//     }

//     public Optional<Appointment> getAppointmentById(Long id) {
//         return appointmentRepository.findById(id);
//     }

//     public List<Appointment> getAppointmentsByUser(Long userId) {
//         return appointmentRepository.findByUserId(userId);
//     }

//     public List<Appointment> getAppointmentsByRepairShop(Long repairShopId) {
//         return appointmentRepository.findByRepairShopId(repairShopId);
//     }

//     public Appointment updateAppointment(Long id, Appointment appointmentDetails) {
//         Appointment appointment = getAppointmentById(id).orElseThrow();
//         appointment.setAppointmentDate(appointmentDetails.getAppointmentDate());
//         appointment.setServiceRequested(appointmentDetails.getServiceRequested());
//         appointment.setStatus(appointmentDetails.getStatus());
//         return appointmentRepository.save(appointment);
//     }

//     public void deleteAppointment(Long id) {
//         Appointment appointment = getAppointmentById(id).orElseThrow();
//         appointmentRepository.delete(appointment);
//     }

//     public Page<Appointment> getPaginatedAppointments(Pageable pageable) {
//         return appointmentRepository.findAll(pageable);
//     }
// }
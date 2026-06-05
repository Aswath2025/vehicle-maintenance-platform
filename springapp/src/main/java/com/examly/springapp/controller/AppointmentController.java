package com.examly.springapp.controller;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        return appointmentService.createAppointment(appointment);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    public Optional<Appointment> getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Appointment> getAppointmentsByUser(@PathVariable Long userId) {
        return appointmentService.getAppointmentsByUser(userId);
    }

    @GetMapping("/repairShop/{repairShopId}")
    public List<Appointment> getAppointmentsByRepairShop(@PathVariable Long repairShopId) {
        return appointmentService.getAppointmentsByRepairShop(repairShopId);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        return appointmentService.updateAppointment(id, appointment);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
    }

    @GetMapping("/paginated")
    public Page<Appointment> getAllAppointments(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "appointmentDate") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir) {
        Sort.Direction direction = sortDir.equalsIgnoreCase("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return appointmentService.getAllAppointments(pageable);
    }

    @GetMapping("/service")
    public Page<Appointment> getAppointmentsByServiceRequested(@RequestParam String serviceRequested,
            Pageable pageable) {
        return appointmentService.getAppointmentsByServiceRequested(serviceRequested, pageable);
    }
}
// package com.examly.springapp.controller;

// import com.examly.springapp.model.Appointment;
// import com.examly.springapp.service.AppointmentService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.data.domain.Pageable;
// import org.springframework.data.domain.Sort;
// import org.springframework.web.bind.annotation.*;
// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/appointments")
// public class AppointmentController {
//     @Autowired
//     private AppointmentService appointmentService;

//     @PostMapping
//     public Appointment createAppointment(@RequestBody Appointment appointment) {
//         return appointmentService.createAppointment(appointment);
//     }

//     @GetMapping
//     public List<Appointment> getAllAppointments() {
//         return appointmentService.getAllAppointments();
//     }

//     @GetMapping("/{id}")
//     public Optional<Appointment> getAppointmentById(@PathVariable Long id) {
//         return appointmentService.getAppointmentById(id);
//     }

//     @GetMapping("/user/{userId}")
//     public List<Appointment> getAppointmentsByUser(@PathVariable Long userId) {
//         return appointmentService.getAppointmentsByUser(userId);
//     }

//     @GetMapping("/repairShop/{repairShopId}")
//     public List<Appointment> getAppointmentsByRepairShop(@PathVariable Long repairShopId) {
//         return appointmentService.getAppointmentsByRepairShop(repairShopId);
//     }

//     @PutMapping("/{id}")
//     public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
//         return appointmentService.updateAppointment(id, appointment);
//     }

//     @DeleteMapping("/{id}")
//     public void deleteAppointment(@PathVariable Long id) {
//         appointmentService.deleteAppointment(id);
//     }

//     @GetMapping("/paginated")
//     public Page<Appointment> getPaginatedAppointments(@RequestParam(defaultValue = "0") int page,
//             @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "appointmentDate") String sortBy,
//             @RequestParam(defaultValue = "ASC") String sortDir) {
//         Sort.Direction direction = sortDir.equalsIgnoreCase("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;
//         Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
//         return appointmentService.getPaginatedAppointments(pageable);
//     }
// }
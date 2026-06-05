package com.examly.springapp.model;

import lombok.Getter;
import lombok.Setter;
import java.util.List;
import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@Entity
@Table(name = "repair_shops")
public class RepairShop {
    @Id
    // @ManyToOne
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String description;
    private double rating;
    @OneToMany(mappedBy = "repairShop", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Appointment> appointments;

    public RepairShop() {
    }

    public RepairShop(String name, String address, String phone, String email, String description, double rating) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.rating = rating;
    }
}
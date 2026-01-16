package com.restaurant.inventory.service.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table (name = "ingredients")
@Data
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double quantity;

    @Column(nullable = false)
    private String unit;

    @Column(name = "reorderLevel")
    private Double reorderLevel;

    @UpdateTimestamp
    @Column(name = "lastUpdated")
    private LocalDateTime lastUpdated;
}

//This model function naman is sya yung need para maayos na malagay yung items sa database. as we can see, meron syang @id na may @generated
//value. meaning nag aauto increment yung ids para di na sya maulit ulit. para mas maunderstand natin sya ang laman kasi ng database natin are
//id, name, quantity, unit, reorderlevel (yung reorder level guys is sya yung parang alarm para di mag out of stock yung items),
// and lastupdated.
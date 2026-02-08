package com.f1.management.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "races")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Race {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String circuit;
    
    @Column(nullable = false)
    private String country;
    
    @Column(nullable = false)
    private LocalDate date;
    
    private Integer laps;
    
    private Double circuitLength;
    
    private String winner;
    
    private String fastestLap;
    
    @Column(length = 1000)
    private String notes;
}

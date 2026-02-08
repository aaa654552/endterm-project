package com.f1.management.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "drivers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Driver extends Person {
    
    @Column(unique = true, nullable = false)
    private Integer driverNumber;
    
    @Column(nullable = false)
    private String team;
    
    private Integer worldChampionships;
    
    private Integer raceWins;
    
    private Integer podiums;
    
    @Builder
    public Driver(Long id, String firstName, String lastName, String nationality, 
                  Integer age, Integer driverNumber, String team, 
                  Integer worldChampionships, Integer raceWins, Integer podiums) {
        super(id, firstName, lastName, nationality, age);
        this.driverNumber = driverNumber;
        this.team = team;
        this.worldChampionships = worldChampionships;
        this.raceWins = raceWins;
        this.podiums = podiums;
    }
    
    @Override
    public String getRole() {
        return "DRIVER";
    }
}

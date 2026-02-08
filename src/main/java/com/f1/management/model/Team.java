package com.f1.management.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "teams")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Team {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String base;
    
    @Column(nullable = false)
    private String teamChief;
    
    private String technicalChief;
    
    private String chassis;
    
    private String powerUnit;
    
    private Integer constructorChampionships;
    
    private Integer raceWins;
    
    private Integer polePositions;
}

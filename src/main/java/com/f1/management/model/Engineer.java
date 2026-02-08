package com.f1.management.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "engineers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Engineer extends Person {
    
    @Column(nullable = false)
    private String specialization;
    
    @Column(nullable = false)
    private String team;
    
    private Integer yearsExperience;
    
    @Builder
    public Engineer(Long id, String firstName, String lastName, String nationality, 
                    Integer age, String specialization, String team, Integer yearsExperience) {
        super(id, firstName, lastName, nationality, age);
        this.specialization = specialization;
        this.team = team;
        this.yearsExperience = yearsExperience;
    }
    
    @Override
    public String getRole() {
        return "ENGINEER";
    }
}

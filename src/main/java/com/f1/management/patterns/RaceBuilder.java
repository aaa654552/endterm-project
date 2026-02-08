package com.f1.management.patterns;

import com.f1.management.model.Race;
import java.time.LocalDate;

public class RaceBuilder {
    private String name;
    private String circuit;
    private String country;
    private LocalDate date;
    private Integer laps;
    private Double circuitLength;
    private String winner;
    private String fastestLap;
    private String notes;
    
    public RaceBuilder withName(String name) {
        this.name = name;
        return this;
    }
    
    public RaceBuilder withCircuit(String circuit) {
        this.circuit = circuit;
        return this;
    }
    
    public RaceBuilder withCountry(String country) {
        this.country = country;
        return this;
    }
    
    public RaceBuilder withDate(LocalDate date) {
        this.date = date;
        return this;
    }
    
    public RaceBuilder withLaps(Integer laps) {
        this.laps = laps;
        return this;
    }
    
    public RaceBuilder withCircuitLength(Double circuitLength) {
        this.circuitLength = circuitLength;
        return this;
    }
    
    public RaceBuilder withWinner(String winner) {
        this.winner = winner;
        return this;
    }
    
    public RaceBuilder withFastestLap(String fastestLap) {
        this.fastestLap = fastestLap;
        return this;
    }
    
    public RaceBuilder withNotes(String notes) {
        this.notes = notes;
        return this;
    }
    
    public Race build() {
        if (name == null || circuit == null || country == null || date == null) {
            throw new IllegalStateException("Required fields: name, circuit, country, date");
        }
        
        return Race.builder()
                .name(name)
                .circuit(circuit)
                .country(country)
                .date(date)
                .laps(laps)
                .circuitLength(circuitLength)
                .winner(winner)
                .fastestLap(fastestLap)
                .notes(notes)
                .build();
    }
}

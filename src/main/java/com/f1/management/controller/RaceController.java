package com.f1.management.controller;

import com.f1.management.model.Race;
import com.f1.management.service.RaceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/races")
public class RaceController {

    private final RaceService service;

    public RaceController(RaceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Race>> getAllRaces() {
        return ResponseEntity.ok(service.getAllRaces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Race> getRaceById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getRaceById(id));
    }

    @PostMapping
    public ResponseEntity<Race> createRace(@Valid @RequestBody Race race) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createRace(race));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Race> updateRace(@PathVariable Long id, @Valid @RequestBody Race race) {
        return ResponseEntity.ok(service.updateRace(id, race));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRace(@PathVariable Long id) {
        service.deleteRace(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/country/{country}")
    public ResponseEntity<List<Race>> getRacesByCountry(@PathVariable String country) {
        return ResponseEntity.ok(service.getRacesByCountry(country));
    }

    @GetMapping("/winner/{winner}")
    public ResponseEntity<List<Race>> getRacesByWinner(@PathVariable String winner) {
        return ResponseEntity.ok(service.getRacesByWinner(winner));
    }
}

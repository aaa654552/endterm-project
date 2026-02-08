package com.f1.management.controller;

import com.f1.management.model.Engineer;
import com.f1.management.service.EngineerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {

    private final EngineerService service;

    public EngineerController(EngineerService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Engineer>> getAllEngineers() {
        return ResponseEntity.ok(service.getAllEngineers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Engineer> getEngineerById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEngineerById(id));
    }

    @PostMapping
    public ResponseEntity<Engineer> createEngineer(@Valid @RequestBody Engineer engineer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createEngineer(engineer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Engineer> updateEngineer(@PathVariable Long id, @Valid @RequestBody Engineer engineer) {
        return ResponseEntity.ok(service.updateEngineer(id, engineer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEngineer(@PathVariable Long id) {
        service.deleteEngineer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/team/{team}")
    public ResponseEntity<List<Engineer>> getEngineersByTeam(@PathVariable String team) {
        return ResponseEntity.ok(service.getEngineersByTeam(team));
    }

    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Engineer>> getEngineersBySpecialization(@PathVariable String specialization) {
        return ResponseEntity.ok(service.getEngineersBySpecialization(specialization));
    }
}

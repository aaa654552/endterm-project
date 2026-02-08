package com.f1.management.controller;

import com.f1.management.model.Team;
import com.f1.management.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamService service;

    public TeamController(TeamService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Team>> getAllTeams() {
        return ResponseEntity.ok(service.getAllTeams());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Team> getTeamById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getTeamById(id));
    }

    @PostMapping
    public ResponseEntity<Team> createTeam(@Valid @RequestBody Team team) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTeam(team));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Team> updateTeam(@PathVariable Long id, @Valid @RequestBody Team team) {
        return ResponseEntity.ok(service.updateTeam(id, team));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        service.deleteTeam(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/base/{base}")
    public ResponseEntity<List<Team>> getTeamsByBase(@PathVariable String base) {
        return ResponseEntity.ok(service.getTeamsByBase(base));
    }

    @GetMapping("/powerunit/{powerUnit}")
    public ResponseEntity<List<Team>> getTeamsByPowerUnit(@PathVariable String powerUnit) {
        return ResponseEntity.ok(service.getTeamsByPowerUnit(powerUnit));
    }
}

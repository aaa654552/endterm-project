package com.f1.management.service;

import com.f1.management.exception.ResourceNotFoundException;
import com.f1.management.model.Team;
import com.f1.management.patterns.LoggingService;
import com.f1.management.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private final TeamRepository repository;
    private final LoggingService logger = LoggingService.getInstance();

    public TeamService(TeamRepository repository) {
        this.repository = repository;
    }

    public List<Team> getAllTeams() {
        logger.info("Fetching all teams");
        return repository.findAll();
    }

    public Team getTeamById(Long id) {
        logger.info("Fetching team with id: " + id);
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team", id));
    }

    public Team createTeam(Team team) {
        logger.info("Creating new team: " + team.getName());
        return repository.save(team);
    }

    public Team updateTeam(Long id, Team teamDetails) {
        logger.info("Updating team with id: " + id);
        Team team = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team", id));

        team.setName(teamDetails.getName());
        team.setBase(teamDetails.getBase());
        team.setTeamChief(teamDetails.getTeamChief());
        team.setTechnicalChief(teamDetails.getTechnicalChief());
        team.setChassis(teamDetails.getChassis());
        team.setPowerUnit(teamDetails.getPowerUnit());
        team.setConstructorChampionships(teamDetails.getConstructorChampionships());
        team.setRaceWins(teamDetails.getRaceWins());
        team.setPolePositions(teamDetails.getPolePositions());

        return repository.save(team);
    }

    public void deleteTeam(Long id) {
        logger.info("Deleting team with id: " + id);
        Team team = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team", id));
        repository.delete(team);
    }

    public List<Team> getTeamsByBase(String base) {
        logger.info("Fetching teams by base: " + base);
        return repository.findByBase(base);
    }

    public List<Team> getTeamsByPowerUnit(String powerUnit) {
        logger.info("Fetching teams by power unit: " + powerUnit);
        return repository.findByPowerUnit(powerUnit);
    }
}

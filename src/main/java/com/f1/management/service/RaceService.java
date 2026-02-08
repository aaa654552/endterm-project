package com.f1.management.service;

import com.f1.management.exception.ResourceNotFoundException;
import com.f1.management.model.Race;
import com.f1.management.patterns.LoggingService;
import com.f1.management.patterns.RaceBuilder;
import com.f1.management.repository.RaceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RaceService {

    private final RaceRepository repository;
    private final LoggingService logger = LoggingService.getInstance();

    public RaceService(RaceRepository repository) {
        this.repository = repository;
    }

    public List<Race> getAllRaces() {
        logger.info("Fetching all races");
        return repository.findAll();
    }

    public Race getRaceById(Long id) {
        logger.info("Fetching race with id: " + id);
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Race", id));
    }

    public Race createRace(Race race) {
        logger.info("Creating new race: " + race.getName());
        return repository.save(race);
    }
    
    public Race createRaceWithBuilder(String name, String circuit, String country, LocalDate date) {
        logger.info("Creating race using Builder pattern: " + name);
        Race race = new RaceBuilder()
                .withName(name)
                .withCircuit(circuit)
                .withCountry(country)
                .withDate(date)
                .build();
        return repository.save(race);
    }

    public Race updateRace(Long id, Race raceDetails) {
        logger.info("Updating race with id: " + id);
        Race race = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Race", id));

        race.setName(raceDetails.getName());
        race.setCircuit(raceDetails.getCircuit());
        race.setCountry(raceDetails.getCountry());
        race.setDate(raceDetails.getDate());
        race.setLaps(raceDetails.getLaps());
        race.setCircuitLength(raceDetails.getCircuitLength());
        race.setWinner(raceDetails.getWinner());
        race.setFastestLap(raceDetails.getFastestLap());
        race.setNotes(raceDetails.getNotes());

        return repository.save(race);
    }

    public void deleteRace(Long id) {
        logger.info("Deleting race with id: " + id);
        Race race = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Race", id));
        repository.delete(race);
    }

    public List<Race> getRacesByCountry(String country) {
        logger.info("Fetching races by country: " + country);
        return repository.findByCountry(country);
    }

    public List<Race> getRacesByWinner(String winner) {
        logger.info("Fetching races won by: " + winner);
        return repository.findByWinner(winner);
    }
}

package com.f1.management.service;

import com.f1.management.exception.ResourceNotFoundException;
import com.f1.management.model.Engineer;
import com.f1.management.patterns.LoggingService;
import com.f1.management.repository.EngineerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EngineerService {

    private final EngineerRepository repository;
    private final LoggingService logger = LoggingService.getInstance();

    public EngineerService(EngineerRepository repository) {
        this.repository = repository;
    }

    public List<Engineer> getAllEngineers() {
        logger.info("Fetching all engineers");
        return repository.findAll();
    }

    public Engineer getEngineerById(Long id) {
        logger.info("Fetching engineer with id: " + id);
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Engineer", id));
    }

    public Engineer createEngineer(Engineer engineer) {
        logger.info("Creating new engineer: " + engineer.getFirstName() + " " + engineer.getLastName());
        return repository.save(engineer);
    }

    public Engineer updateEngineer(Long id, Engineer engineerDetails) {
        logger.info("Updating engineer with id: " + id);
        Engineer engineer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Engineer", id));

        engineer.setFirstName(engineerDetails.getFirstName());
        engineer.setLastName(engineerDetails.getLastName());
        engineer.setNationality(engineerDetails.getNationality());
        engineer.setAge(engineerDetails.getAge());
        engineer.setSpecialization(engineerDetails.getSpecialization());
        engineer.setTeam(engineerDetails.getTeam());
        engineer.setYearsExperience(engineerDetails.getYearsExperience());

        return repository.save(engineer);
    }

    public void deleteEngineer(Long id) {
        logger.info("Deleting engineer with id: " + id);
        Engineer engineer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Engineer", id));
        repository.delete(engineer);
    }

    public List<Engineer> getEngineersByTeam(String team) {
        logger.info("Fetching engineers by team: " + team);
        return repository.findByTeam(team);
    }

    public List<Engineer> getEngineersBySpecialization(String specialization) {
        logger.info("Fetching engineers by specialization: " + specialization);
        return repository.findBySpecialization(specialization);
    }
}

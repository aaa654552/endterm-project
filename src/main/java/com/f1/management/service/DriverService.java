package com.f1.management.service;

import com.f1.management.exception.ResourceNotFoundException;
import com.f1.management.model.Driver;
import com.f1.management.patterns.LoggingService;
import com.f1.management.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository repository;
    private final LoggingService logger = LoggingService.getInstance();

    public DriverService(DriverRepository repository) {
        this.repository = repository;
    }

    public List<Driver> getAllDrivers() {
        logger.info("Fetching all drivers");
        return repository.findAll();
    }

    public Driver getDriverById(Long id) {
        logger.info("Fetching driver with id: " + id);
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver", id));
    }

    public Driver createDriver(Driver driver) {
        logger.info("Creating new driver: " + driver.getFirstName() + " " + driver.getLastName());
        return repository.save(driver);
    }

    public Driver updateDriver(Long id, Driver driverDetails) {
        logger.info("Updating driver with id: " + id);
        Driver driver = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver", id));

        driver.setFirstName(driverDetails.getFirstName());
        driver.setLastName(driverDetails.getLastName());
        driver.setNationality(driverDetails.getNationality());
        driver.setAge(driverDetails.getAge());
        driver.setDriverNumber(driverDetails.getDriverNumber());
        driver.setTeam(driverDetails.getTeam());
        driver.setWorldChampionships(driverDetails.getWorldChampionships());
        driver.setRaceWins(driverDetails.getRaceWins());
        driver.setPodiums(driverDetails.getPodiums());

        return repository.save(driver);
    }

    public void deleteDriver(Long id) {
        logger.info("Deleting driver with id: " + id);
        Driver driver = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver", id));
        repository.delete(driver);
    }

    public List<Driver> getDriversByTeam(String team) {
        logger.info("Fetching drivers by team: " + team);
        return repository.findByTeam(team);
    }

    public List<Driver> getDriversByNationality(String nationality) {
        logger.info("Fetching drivers by nationality: " + nationality);
        return repository.findByNationality(nationality);
    }
}

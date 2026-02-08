package com.f1.management.patterns;

import com.f1.management.model.*;

public class PersonFactory {
    
    public enum PersonType {
        DRIVER,
        ENGINEER
    }
    
    public static Person createPerson(PersonType type) {
        switch (type) {
            case DRIVER:
                return new Driver();
            case ENGINEER:
                return new Engineer();
            default:
                throw new IllegalArgumentException("Unknown person type: " + type);
        }
    }
    
    public static Person createDriver(String firstName, String lastName, String nationality, 
                                     Integer age, Integer driverNumber, String team) {
        Driver driver = new Driver();
        driver.setFirstName(firstName);
        driver.setLastName(lastName);
        driver.setNationality(nationality);
        driver.setAge(age);
        driver.setDriverNumber(driverNumber);
        driver.setTeam(team);
        driver.setWorldChampionships(0);
        driver.setRaceWins(0);
        driver.setPodiums(0);
        return driver;
    }
    
    public static Person createEngineer(String firstName, String lastName, String nationality,
                                       Integer age, String specialization, String team) {
        Engineer engineer = new Engineer();
        engineer.setFirstName(firstName);
        engineer.setLastName(lastName);
        engineer.setNationality(nationality);
        engineer.setAge(age);
        engineer.setSpecialization(specialization);
        engineer.setTeam(team);
        engineer.setYearsExperience(0);
        return engineer;
    }
}

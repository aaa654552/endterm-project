package com.f1.management.repository;

import com.f1.management.model.Race;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RaceRepository extends JpaRepository<Race, Long> {
    List<Race> findByCountry(String country);
    List<Race> findByDateBetween(LocalDate startDate, LocalDate endDate);
    List<Race> findByWinner(String winner);
    List<Race> findByCircuit(String circuit);
}

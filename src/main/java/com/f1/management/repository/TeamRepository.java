package com.f1.management.repository;

import com.f1.management.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByName(String name);
    List<Team> findByBase(String base);
    List<Team> findByPowerUnit(String powerUnit);
    List<Team> findByConstructorChampionshipsGreaterThan(Integer championships);
}

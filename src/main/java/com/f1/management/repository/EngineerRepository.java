package com.f1.management.repository;

import com.f1.management.model.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer, Long> {
    List<Engineer> findByTeam(String team);
    List<Engineer> findBySpecialization(String specialization);
    List<Engineer> findByYearsExperienceGreaterThan(Integer years);
}

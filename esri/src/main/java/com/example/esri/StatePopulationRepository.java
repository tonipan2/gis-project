package com.example.esri;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StatePopulationRepository extends JpaRepository<StatePopulation, Long> {
    Optional<StatePopulation> findByStateName(String stateName);
}

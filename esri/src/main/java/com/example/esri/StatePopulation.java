package com.example.esri;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "state_population")
public class StatePopulation {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @Column (name = "state_name", nullable = false, unique = true)
    private String stateName;

    @Column (name = "population", nullable = false)
    private Long population;

    @Column (name = "date_updated", nullable = false)
    private LocalDateTime dateUpdated;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public Long getPopulation() {
        return population;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public LocalDateTime getDateUpdated() {
        return dateUpdated;
    }

    public void setDateUpdated(LocalDateTime dateUpdated) {
        this.dateUpdated = dateUpdated;
    }
}

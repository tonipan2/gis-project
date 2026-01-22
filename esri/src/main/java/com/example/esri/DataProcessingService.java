package com.example.esri;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DataProcessingService {

    private static final String URL = "https://services.arcgis.com/P3ePLMYs2RVChkJx/ArcGIS/rest/services/USA_Census_Counties/FeatureServer/0/query?where=OBJECTID>0&outFields=POPULATION,STATE_NAME&returnGeometry=false&f=json&resultOffset=0&resultRecordCount=2000";

    private final RestTemplate restTemplate;

    private final StatePopulationRepository repository;

    public DataProcessingService(RestTemplate restTemplate, StatePopulationRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    public void fetchAndProcessData() {

        ArcGisResponse response = restTemplate.getForObject(URL, ArcGisResponse.class);

        if(response == null || response.getFeatures()== null){
            throw new RuntimeException("No features returned.");
        }

        Map<String, Long> populationByState = response.getFeatures()
                .stream()
                .collect(Collectors.groupingBy(
                        f -> f.getAttributes().getSTATE_NAME(),
                        Collectors.summingLong(
                                f -> f.getAttributes().getPOPULATION() != null ? f.getAttributes().getPOPULATION() : 0
                        )
                ));

        populationByState.forEach((state, population) -> {
            StatePopulation entity =
                    repository.findByStateName(state)
                            .orElse(new StatePopulation());

            entity.setStateName(state);
            entity.setPopulation(population);
            entity.setDateUpdated(LocalDateTime.now());

            repository.save(entity);
        });
    }
}

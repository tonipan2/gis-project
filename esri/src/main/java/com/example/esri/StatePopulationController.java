package com.example.esri;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/states_data")
public class StatePopulationController {

    private final StatePopulationRepository stateRepo;

    public StatePopulationController(StatePopulationRepository stateRepo) {
        this.stateRepo = stateRepo;
    }

    @GetMapping("/fetchAll")
    public List<StatePopulation> getStates(){
        return stateRepo.findAll();
    }

    @GetMapping("/search")
    public ResponseEntity<StatePopulation> getState(@RequestParam String stateName){
        return stateRepo.findByStateName(stateName)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

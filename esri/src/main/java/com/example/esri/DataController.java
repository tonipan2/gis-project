package com.example.esri;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/data")
public class DataController {

    private final DataProcessingService dataProcessingService;

    public DataController(DataProcessingService dataProcessingService) {
        this.dataProcessingService = dataProcessingService;
    }

    @PostMapping("/fetch")
    public ResponseEntity<String> fetchData(){
        dataProcessingService.fetchAndProcessData();
        return ResponseEntity.ok("Data successfully fetched.");
    }
}

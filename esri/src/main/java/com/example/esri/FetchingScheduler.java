package com.example.esri;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@EnableScheduling
@Component
public class FetchingScheduler {

    private final DataProcessingService dataProcessingService;

    public FetchingScheduler(DataProcessingService dataProcessingService) {
        this.dataProcessingService = dataProcessingService;
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void updateCensusData(){
        dataProcessingService.fetchAndProcessData();
    }
}

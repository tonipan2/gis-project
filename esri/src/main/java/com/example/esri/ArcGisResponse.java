package com.example.esri;
import java.util.List;

public class ArcGisResponse {

    private List<Feature> features;

    public static class Feature{

        private Attributes attributes;

        public Attributes getAttributes() {
            return attributes;
        }
    }

    public static class Attributes{

        private Long POPULATION;
        private String STATE_NAME;

        public Long getPOPULATION() {
            return POPULATION;
        }

        public String getSTATE_NAME() {
            return STATE_NAME;
        }
    }

    public List<Feature> getFeatures() {
        return features;
    }

}

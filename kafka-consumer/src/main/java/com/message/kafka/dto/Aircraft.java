package com.message.kafka.dto;


public class Aircraft {

    private String aircraftId;
    private String aircraftName;
    private String aircraftCurrentLocation;

    public Aircraft() {
    }

    public Aircraft(String aircraftId, String aircraftName, String aircraftCurrentLocation) {
        this.aircraftId = aircraftId;
        this.aircraftName = aircraftName;
        this.aircraftCurrentLocation = aircraftCurrentLocation;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public String getAircraftName() {
        return aircraftName;
    }

    public String getAircraftCurrentLocation() {
        return aircraftCurrentLocation;
    }

    public void setAircraftId(String aircraftId) {
        this.aircraftId = aircraftId;
    }

    public void setAircraftName(String aircraftName) {
        this.aircraftName = aircraftName;
    }

    public void setAircraftCurrentLocation(String aircraftCurrentLocation) {
        this.aircraftCurrentLocation = aircraftCurrentLocation;
    }

    @Override
    public String toString() {
        return "Aircraft [aircraftId=" + aircraftId + ", aircraftName=" + aircraftName + ", aircraftCurrentLocation="
                + aircraftCurrentLocation + "]";
    } 


}

package com.example.livelocationshare.dto;

import java.time.Instant;

public class CurrentLocationResponse {
    private double latitude;
    private double longitude;
    private Double accuracyM;
    private Instant lastUpdatedAt;
    private boolean active;

    public CurrentLocationResponse(double latitude, double longitude, Double accuracyM,
                                   Instant lastUpdatedAt, boolean active) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.accuracyM = accuracyM;
        this.lastUpdatedAt = lastUpdatedAt;
        this.active = active;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public Double getAccuracyM() { return accuracyM; }
    public Instant getLastUpdatedAt() { return lastUpdatedAt; }
    public boolean isActive() { return active; }
}

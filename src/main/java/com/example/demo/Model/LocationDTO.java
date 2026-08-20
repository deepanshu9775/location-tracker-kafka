package com.example.demo.Model;

public class LocationDTO {
    private String userId;
    private double latitude;
    private double longitude;
    private Long timestamp;

    // Empty constructor - Jackson isi se object banata hai
    public LocationDTO() {
    }

    // All-args constructor
    public LocationDTO(String userId, double latitude, double longitude, Long timestamp) {
        this.userId = userId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "LocationDTO [userId=" + userId + ", latitude=" + latitude + ", longitude=" + longitude + ", timestamp=" + timestamp + "]";
    }
}
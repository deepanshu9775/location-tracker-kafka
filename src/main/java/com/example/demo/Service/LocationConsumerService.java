package com.example.demo.Service;


import com.example.demo.Model.LocationDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class LocationConsumerService {

    // Simple in-memory store - real project mein DB/Redis use karoge
    private Map<String, LocationDTO> latestLocations = new ConcurrentHashMap<>();

    @KafkaListener(topics = "location-updates", groupId = "location-tracker-group")
    public void consumeLocation(LocationDTO location) {
        System.out.println("Received: " + location);
        latestLocations.put(location.getUserId(), location);
    }

    public LocationDTO getLatestLocation(String userId) {
        return latestLocations.get(userId);
    }
}

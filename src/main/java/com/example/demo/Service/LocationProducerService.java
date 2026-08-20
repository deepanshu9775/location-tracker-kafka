package com.example.demo.Service;


import com.example.demo.Model.LocationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class LocationProducerService {
	
    @Autowired
    private KafkaTemplate<String, LocationDTO> kafkaTemplate;

    private static final String TOPIC = "location-updates";

    public void sendLocation(LocationDTO location) {
        kafkaTemplate.send(TOPIC, location.getUserId(), location);
        System.out.println("Sent location: " + location);
    }
}

package com.example.demo.Controller;



import com.example.demo.Model.LocationDTO;
import com.example.demo.Service.LocationConsumerService;
import com.example.demo.Service.LocationProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    @Autowired
    private LocationProducerService producerService;
    
    @Autowired
    private LocationConsumerService consumerService;

    @PostMapping("/update")
    public String updateLocation(@RequestBody LocationDTO location) {
        location.setTimestamp(System.currentTimeMillis());
        producerService.sendLocation(location);
        return "Location sent successfully!";
    }
    @GetMapping("/latest/{userId}")
    public LocationDTO getLatestLocation(@PathVariable String userId) {
        return consumerService.getLatestLocation(userId);
    }
}
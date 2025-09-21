package com.fleetmanagement.vehicle.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fleetmanagement.vehicle.entity.GeoLocation;
import com.fleetmanagement.vehicle.entity.Vehicle;
import com.fleetmanagement.vehicle.service.LocationPublisherService;
import com.fleetmanagement.vehicle.service.VehicleService;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
@AllArgsConstructor
@Slf4j
public class KafkaConsumer {

    private final VehicleService vehicleService;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    LocationPublisherService  locationPublisherService;

    @KafkaListener(topics = "location-topic", groupId = "location-group-1")
    public void consume(String message) {
        try {
            System.out.println("message: "+message);
            Vehicle vehicle = objectMapper.readValue(message, Vehicle.class);
            log.info("vehicle info: {},{}",vehicle.getVehicleId(),vehicle.getVehicleLocation().getLatitude());

            locationPublisherService.push(vehicle.getVehicleLocation());
            vehicleService.updateLocation(vehicle);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


    }

}

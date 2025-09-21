package com.fleetmanagement.vehicle.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fleetmanagement.vehicle.entity.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class KafkaProducer {
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String,String> kafkaTemplate;

    public void sendVehicleCreated(Vehicle vehicle) throws JsonProcessingException {
        kafkaTemplate.send("vehicle-topic",objectMapper.writeValueAsString(vehicle));
        System.out.println("message sent: " + vehicle.getVehicleId());
    }
}


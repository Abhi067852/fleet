package com.fleetmanagement.vehicle.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fleetmanagement.vehicle.entity.GeoLocation;
import com.fleetmanagement.vehicle.entity.Location;
import com.fleetmanagement.vehicle.entity.Vehicle;
import com.fleetmanagement.vehicle.kafka.KafkaProducer;
import com.fleetmanagement.vehicle.repository.VehicleRepository;
import com.fleetmanagement.vehicle.utils.ApplicationUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private KafkaProducer kafkaProducer;

    @Autowired
    private ObjectMapper objectMapper;

    public Vehicle getVehicleById(String vehicleId){
        return vehicleRepository.findByvehicleId(vehicleId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Vehicle with ID " + vehicleId + " not found"
        ));
    }

    public Vehicle createVehicle(Vehicle vehicle) throws JsonProcessingException {
        vehicle.setVehicleId(ApplicationUtility.generateVehicleId());
        Location location= ApplicationUtility.getLocation();
        GeoLocation geoLocation = GeoLocation.builder().latitude(location.getLat()).longitude(location.getLon()).build();
        vehicle.setVehicleLocation(geoLocation);
        vehicle = vehicleRepository.save(vehicle);
        kafkaProducer.sendVehicleCreated(vehicle);
        return vehicle;
    }


    public Vehicle updateVehicle(String id,Vehicle vehicle) throws JsonMappingException {
       Vehicle existingVehicle  = getVehicleById(id);
       Vehicle updatedVehicle = objectMapper.updateValue(existingVehicle,vehicle);
       return vehicleRepository.save(updatedVehicle);
    }

    public void deleteVehicle(String id) {
        Vehicle vehicle  = getVehicleById(id);
        if(vehicle!=null) {
            vehicleRepository.delete(vehicle);
        }
    }

    public void updateLocation(Vehicle vehicle) {
        Vehicle existindVehicle = getVehicleById(vehicle.getVehicleId());
        existindVehicle.setVehicleLocation(vehicle.getVehicleLocation());
        vehicleRepository.save(existindVehicle);
    }
}

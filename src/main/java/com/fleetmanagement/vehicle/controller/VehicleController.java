package com.fleetmanagement.vehicle.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fleetmanagement.vehicle.entity.GeoLocation;
import com.fleetmanagement.vehicle.entity.Vehicle;
import com.fleetmanagement.vehicle.service.LocationPublisherService;
import com.fleetmanagement.vehicle.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
@Tag(name = "Vehicle Controller", description = "CRUD operations for vehicles")
public class VehicleController {

    @Autowired
    VehicleService vehicleService;

    @Autowired
    LocationPublisherService publisherService;


    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle by ID")
    public Vehicle getVehicleById(@PathVariable String id) {
        return vehicleService.getVehicleById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new vehicle")
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) throws JsonProcessingException {
        return vehicleService.createVehicle(vehicle);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing vehicle")
    public Vehicle updateVehicle(@PathVariable String id, @RequestParam Vehicle vehicle) throws JsonMappingException {
        return vehicleService.updateVehicle(id,vehicle);

    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a vehicle")
    public String deleteVehicle(@PathVariable String id) {
        vehicleService.deleteVehicle(id);
        return "Vehicle with ID " + id + " deleted.";
    }

    @GetMapping(path = "/locations/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<GeoLocation> streamLocations() {
        return publisherService.stream();
    }

}


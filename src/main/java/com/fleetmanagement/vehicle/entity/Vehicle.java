package com.fleetmanagement.vehicle.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("Vehicle")
@Data
@Builder
@Getter
@Setter
@AllArgsConstructor
public class Vehicle {

    @Id
    String id;
    String vehicleId;
    String vehicleName;
    String startDate;
    GeoLocation vehicleLocation;
    String driverName;
    Integer fuelLevel;
}

package com.fleetmanagement.vehicle.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class Location {
    double lat;
    double lon;
}

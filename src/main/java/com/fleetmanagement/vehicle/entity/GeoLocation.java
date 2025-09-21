package com.fleetmanagement.vehicle.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class GeoLocation {

    Double latitude;

    Double longitude;
}
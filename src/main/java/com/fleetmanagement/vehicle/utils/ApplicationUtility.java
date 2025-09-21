package com.fleetmanagement.vehicle.utils;

import com.fleetmanagement.vehicle.entity.GeoLocation;
import com.fleetmanagement.vehicle.entity.Location;
import lombok.AllArgsConstructor;
import lombok.experimental.UtilityClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

import java.util.Locale;

@UtilityClass
public class ApplicationUtility {



    public static String generateVehicleId(){
        return "LOGX"+System.currentTimeMillis();
    }

    public static Location getLocation() {
        RestTemplate restTemplate = new RestTemplate();
        String apiUrl = "http://ip-api.com/json/"; // detects caller's public IP
        return restTemplate.getForObject(apiUrl, Location.class);
    }
}

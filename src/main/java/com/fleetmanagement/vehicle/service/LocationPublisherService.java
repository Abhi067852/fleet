package com.fleetmanagement.vehicle.service;


import com.fleetmanagement.vehicle.entity.GeoLocation;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Service
public class LocationPublisherService {

    private final Sinks.Many<GeoLocation> sink = Sinks.many().multicast().onBackpressureBuffer();

    public void push(GeoLocation loc) {
        sink.tryEmitNext(loc);
    }

    public Flux<GeoLocation> stream() {
        return sink.asFlux();
    }
}
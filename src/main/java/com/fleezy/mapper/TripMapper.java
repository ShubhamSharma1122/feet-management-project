package com.fleezy.mapper;

import com.fleezy.dto.TripDto;
import com.fleezy.entity.Driver;
import com.fleezy.entity.Trip;
import com.fleezy.entity.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class TripMapper {
    public Trip tripDtoToEntity(TripDto dto, Vehicle vehicle, Driver driver) {
        if (dto == null) return null;

        Trip trip = new Trip();
        trip.setTripId(dto.getTripId());
        trip.setVehicle(vehicle);
        
        
        trip.setDriver(driver);
        trip.setStartLocation(dto.getStartLocation());
        trip.setEndLocation(dto.getEndLocation());
        
        
        trip.setTotalDistance(dto.getTotalDistance());
        trip.setStartDate(dto.getStartDate());
        trip.setEndDate(dto.getEndDate());
        trip.setTripStatus(dto.getTripStatus());

        return trip;
    }

    public TripDto tripEntityToDto(Trip trip) {
        if (trip == null) return null;

        TripDto dto = new TripDto();
        dto.setTripId(trip.getTripId());
        dto.setVehicleId(trip.getVehicle() != null ? trip.getVehicle().getVehicleId() : null);
        dto.setDriverId(trip.getDriver() != null ? trip.getDriver().getDriverId() : null);
        dto.setStartLocation(trip.getStartLocation());
        dto.setEndLocation(trip.getEndLocation());
        dto.setTotalDistance(trip.getTotalDistance());
        dto.setStartDate(trip.getStartDate());
        dto.setEndDate(trip.getEndDate());
        dto.setTripStatus(trip.getTripStatus());

        return dto;
    }

}

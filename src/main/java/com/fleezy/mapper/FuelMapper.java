package com.fleezy.mapper;

import com.fleezy.dto.FuelDto;
import com.fleezy.entity.Fuel;
import org.springframework.stereotype.Component;

@Component
public class FuelMapper {
    public  Fuel toEntity(FuelDto dto) {
        if (dto == null) return null;

        Fuel fuel = new Fuel();
        fuel.setFuelId(dto.getFuelId());
       
        fuel.setFuelRefillDate(dto.getFuelRefillDate());
        fuel.setFuelQuantity(dto.getFuelQuantity());
        fuel.setCost(dto.getCost());
        fuel.setFuelType(dto.getFuelType());
        return fuel;
    }

    public  FuelDto toDto(Fuel fuel) {
        if (fuel == null) return null;

        FuelDto dto = new FuelDto();
        dto.setFuelId(fuel.getFuelId());
        dto.setVehicleId(fuel.getVehicle() != null ? fuel.getVehicle().getVehicleId() : null);
        dto.setDriverId(fuel.getDriver() != null ? fuel.getDriver().getDriverId() : null);
        dto.setFuelRefillDate(fuel.getFuelRefillDate());
        dto.setFuelQuantity(fuel.getFuelQuantity());
        dto.setCost(fuel.getCost());
        dto.setFuelType(fuel.getFuelType());
        return dto;
    }

}

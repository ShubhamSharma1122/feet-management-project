package com.fleezy.mapper;

import com.fleezy.dto.VehicleDto;
import com.fleezy.entity.Driver;
import com.fleezy.entity.Maintenance;
import com.fleezy.entity.User;
import com.fleezy.entity.Vehicle;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class VehicleMapper {

    public Vehicle toEntity(VehicleDto dto, Driver driver, User user, List<Maintenance> maintenances) {
        if (dto == null) return null;

        Vehicle vehicle = new Vehicle();

        // only set ID if not null (important!)
        if (dto.getVehicleId() != null) {
            vehicle.setVehicleId(dto.getVehicleId());
        }

        vehicle.setVehicleNo(dto.getVehicleNo());
        vehicle.setVehicleMake(dto.getVehicleMake());
        vehicle.setVehicleModel(dto.getVehicleModel());
        vehicle.setVehiclePurchaseYear(dto.getVehiclePurchaseYear());
        vehicle.setVehicleMileage(dto.getVehicleMileage());
        vehicle.setVehicleInsuranceExpiryDate(dto.getVehicleInsuranceExpiryDate());

        vehicle.setDriver(driver);
        vehicle.setUser(user);
        vehicle.setVehicleMaintenanceRecords(maintenances);

        return vehicle;
    }

    public VehicleDto toDto(Vehicle vehicle) {
        if (vehicle == null) return null;

        VehicleDto dto = new VehicleDto();
        dto.setVehicleId(vehicle.getVehicleId());
        dto.setVehicleNo(vehicle.getVehicleNo());
        dto.setVehicleMake(vehicle.getVehicleMake());
        dto.setVehicleModel(vehicle.getVehicleModel());
        dto.setVehiclePurchaseYear(vehicle.getVehiclePurchaseYear());
        dto.setVehicleMileage(vehicle.getVehicleMileage());
        dto.setVehicleInsuranceExpiryDate(vehicle.getVehicleInsuranceExpiryDate());

        if (vehicle.getDriver() != null) {
            dto.setDriverId(vehicle.getDriver().getDriverId());
        }

        if (vehicle.getUser() != null) {
            dto.setUserId(vehicle.getUser().getUserId());
        }

        if (vehicle.getVehicleMaintenanceRecords() != null) {
            List<Integer> maintenanceIds = vehicle.getVehicleMaintenanceRecords()
                    .stream()
                    .map(Maintenance::getMaintenanceId)
                    .collect(Collectors.toList());
            dto.setMaintenances(maintenanceIds);
        }

        return dto;
    }
}
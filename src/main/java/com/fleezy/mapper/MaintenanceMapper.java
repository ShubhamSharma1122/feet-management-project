package com.fleezy.mapper;

import com.fleezy.dto.MaintenanceDto;
import com.fleezy.entity.Maintenance;
import com.fleezy.entity.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {
    public  Maintenance toEntity(MaintenanceDto dto, Vehicle vehicle) {
        Maintenance maintenance = new Maintenance();
        maintenance.setMaintenanceId(dto.getMaintenanceId());
        maintenance.setVehicle(vehicle);
        maintenance.setServiceDate(dto.getServiceDate());
        maintenance.setDescription(dto.getDescription());
        maintenance.setCost(dto.getCost());
        maintenance.setServiceProvider(dto.getServiceProvider());
        return maintenance;
    }
    public  MaintenanceDto toDto(Maintenance maintenance) {
        MaintenanceDto dto = new MaintenanceDto();
        dto.setMaintenanceId(maintenance.getMaintenanceId());
        dto.setVehicleId(maintenance.getVehicle().getVehicleId());
        dto.setServiceDate(maintenance.getServiceDate());
        dto.setDescription(maintenance.getDescription());
        dto.setCost(maintenance.getCost());
        dto.setServiceProvider(maintenance.getServiceProvider());
        return dto;
    }
}
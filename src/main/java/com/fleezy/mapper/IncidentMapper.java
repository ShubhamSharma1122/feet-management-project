package com.fleezy.mapper;

import com.fleezy.dto.IncidentDto;
import com.fleezy.entity.Driver;
import com.fleezy.entity.Incident;
import com.fleezy.entity.User;
import com.fleezy.entity.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class IncidentMapper {

	public Incident toEntity(IncidentDto dto, Vehicle vehicle, Driver driver, User user) {
		Incident incident = new Incident();
		incident.setIncidentId(dto.getIncidentId());
		incident.setVehicle(vehicle);
		incident.setDriver(driver);
		incident.setUser(user);
		incident.setIncidentDate(dto.getIncidentDate());
		incident.setIncidentDescription(dto.getIncidentDescription());
		incident.setDamageAssessment(dto.getDamageAssessment());
		incident.setInsuranceStatusType(dto.getInsuranceStatusType());
		return incident;
	}

	public IncidentDto toDto(Incident incident) {
		IncidentDto dto = new IncidentDto();
		dto.setIncidentId(incident.getIncidentId());
		dto.setVehicleId(incident.getVehicle() != null ? incident.getVehicle().getVehicleId() : null);
		dto.setDriverId(incident.getDriver() != null ? incident.getDriver().getDriverId() : null);
		dto.setUserId(incident.getUser() != null ? incident.getUser().getUserId() : null);
		dto.setIncidentDate(incident.getIncidentDate());
		dto.setIncidentDescription(incident.getIncidentDescription());
		dto.setDamageAssessment(incident.getDamageAssessment());
		dto.setInsuranceStatusType(incident.getInsuranceStatusType());
		return dto;
	}
}

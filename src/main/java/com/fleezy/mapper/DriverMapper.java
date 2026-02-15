package com.fleezy.mapper;

import com.fleezy.dto.DriverDto;
import com.fleezy.entity.Driver;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

	public Driver toEntity(DriverDto dto) {
		Driver driver = new Driver();
		driver.setDriverId(dto.getDriverId());
		driver.setLicenseNumber(dto.getLicenseNumber());
		driver.setLicenseExpiryDate(dto.getLicenseExpiryDate());
		driver.setAddress(dto.getAddress());
		driver.setAge(dto.getAge());
		driver.setPhoneNo(dto.getPhoneNo());
		return driver;
	}

	public DriverDto toDto(Driver driver) {
		DriverDto dto = new DriverDto();
		dto.setDriverId(driver.getDriverId());
		dto.setUserId(driver.getUser() != null ? driver.getUser().getUserId() : null);
		dto.setVehicleId(driver.getVehicle() != null ? driver.getVehicle().getVehicleId() : null);
		dto.setLicenseNumber(driver.getLicenseNumber());
		dto.setLicenseExpiryDate(driver.getLicenseExpiryDate());
		dto.setAddress(driver.getAddress());
		dto.setAge(driver.getAge());
		dto.setPhoneNo(driver.getPhoneNo());
		return dto;
	}
}
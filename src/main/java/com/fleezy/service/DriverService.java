package com.fleezy.service;

import com.fleezy.dto.DriverDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DriverService {

	public void addDriver(DriverDto driverDto);
	public Page<DriverDto> showDrivers(Pageable pageable);
	public void deleteDriver(Integer id);
	public void editDriver(DriverDto driverDto);
}
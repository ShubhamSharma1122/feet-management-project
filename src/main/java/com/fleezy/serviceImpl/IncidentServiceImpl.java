package com.fleezy.serviceImpl;


import com.fleezy.exceptionhandler.IncidentNotFoundException;
import com.fleezy.mapper.IncidentMapper;
import com.fleezy.reposistory.IncidentRepository;
import com.fleezy.service.IncidentService;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import com.fleezy.dto.IncidentDto;
import com.fleezy.entity.Driver;
import com.fleezy.entity.Incident;
import com.fleezy.entity.User;
import com.fleezy.entity.Vehicle;
import com.fleezy.reposistory.DriverReposistory;
import com.fleezy.reposistory.UserRepository;
import com.fleezy.reposistory.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Slf4j
@Transactional(rollbackFor = Throwable.class)
public class IncidentServiceImpl implements IncidentService {

	private final IncidentRepository incidentRepository;
	private final UserRepository userRepository;
	private final DriverReposistory driverRepository;
	private final VehicleRepository vehicleRepository;
	private final IncidentMapper incidentMapper;

	public IncidentServiceImpl(IncidentRepository incidentRepository, UserRepository userRepository,
			DriverReposistory driverRepository, VehicleRepository vehicleRepository, IncidentMapper incidentMapper) {
		this.incidentRepository = incidentRepository;
		this.userRepository = userRepository;
		this.driverRepository = driverRepository;
		this.vehicleRepository = vehicleRepository;
		this.incidentMapper = incidentMapper;
	}

	/**
	 * add Incident
	 */
	@Override
	public void addIncident(@NotNull IncidentDto dto) {
       log.info("Entering add Incident IncidentService");
		Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));

		Driver driver = driverRepository.findById(dto.getDriverId())
				.orElseThrow(() -> new RuntimeException("Driver not found"));

		/**
		 * checking whether vehicle has a driver
		 */
		Driver assignedDriver = vehicle.getDriver();
		if (assignedDriver == null) {
			throw new RuntimeException("This vehicle does not have a driver assigned");
		}

		/**
		 * checking whether vehicle with driver should be same
		 */
		if (!assignedDriver.getDriverId().equals(driver.getDriverId())) {
			throw new RuntimeException("The vehicle and driver are mismatched");
		}

		User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));

		Incident incident = incidentMapper.toEntity(dto, vehicle, driver, user);
		incidentRepository.save(incident);
		log.info("Exiting add Incident IncidentService");
	}

	/**
	 * show incident
	 */

	@Override
	public Page<IncidentDto> showIncidents(Pageable pageable) {
		log.info("Entering showIncidents IncidentService");
		Page<Incident> incidentPage = incidentRepository.findAll(pageable);
		Page<IncidentDto> dtoPage = incidentPage.map(incidentMapper::toDto);
		log.info("Exiting showIncidents IncidentService");
		return dtoPage;
	}

	/**
	 * delete incident
	 */
	@Override
	public void deleteIncident(Integer id) {
		log.info("Entering deleteIncident IncidentService");
		if(!incidentRepository.existsById(id))
		{
			throw new IncidentNotFoundException("Incident not found");
		}
		incidentRepository.deleteById(id);
		log.info("Exiting deleteIncident IncidentService");
	}

	/**
	 * edit incident
	 */
    @Override
	public void editIncident(IncidentDto dto) {
		log.info("Entering editIncident IncidentService");
		/**
		 * checking vehile is present
		 */
		Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));

		/**
		 * checking driver is present
		 */
		Driver driver = driverRepository.findById(dto.getDriverId())
				.orElseThrow(() -> new RuntimeException("Driver not found"));

		/**
		 * checking whether user is present
		 */
		User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));

		Incident incident = incidentMapper.toEntity(dto, vehicle, driver, user);

		incidentRepository.updateIncident(incident.getIncidentId(), incident.getIncidentDate(),
				incident.getIncidentDescription(), incident.getDamageAssessment(), incident.getInsuranceStatusType());

		log.info("Exiting editIncident IncidentService");
	}

}

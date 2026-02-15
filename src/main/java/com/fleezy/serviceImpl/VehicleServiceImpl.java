package com.fleezy.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import com.fleezy.entity.Maintenance;
import com.fleezy.exceptionhandler.*;
import com.fleezy.mapper.VehicleMapper;
import com.fleezy.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.fleezy.dto.VehicleDto;
import com.fleezy.entity.Driver;
import com.fleezy.entity.User;
import com.fleezy.entity.Vehicle;
import com.fleezy.reposistory.DriverReposistory;
import com.fleezy.reposistory.MaintenanceReposistory;
import com.fleezy.reposistory.UserRepository;
import com.fleezy.reposistory.VehicleRepository;
import jakarta.validation.Valid;

@Service
@Slf4j
@Transactional(rollbackFor = Throwable.class)
public class VehicleServiceImpl implements VehicleService {

	private final VehicleRepository vehicleRepository;
	private final DriverReposistory driverRepository;
	private final UserRepository userRepository;
	private final MaintenanceReposistory maintenanceReposistory;

	@Autowired
	private VehicleMapper vehicleMapper;


	public VehicleServiceImpl(VehicleRepository vehicleRepository, DriverReposistory driverRepository,
			UserRepository userRepository, MaintenanceReposistory maintenanceReposistory) {
		this.vehicleRepository = vehicleRepository;
		this.driverRepository = driverRepository;
		this.userRepository = userRepository;
		this.maintenanceReposistory = maintenanceReposistory;
	}

	/**
	 * add Vehicle
	 */
	@Override
	public void addVehicle(@Valid @RequestBody @NotNull VehicleDto vehicleDto) {
       log.info("Entering add Vehicle VehicleServiceImpl");
		/**
		 * checking whether driver is present
		 */
		Driver driver = null;
		if (vehicleDto.getDriverId() != null) {
			driver = driverRepository.findById(vehicleDto.getDriverId())
					.orElseThrow(() -> new DriverNotFoundException("Driver not found"));
		}

		/**
		 * checking whether User is present
		 */
		User user = userRepository.findById(vehicleDto.getUserId())
				.orElseThrow(() -> new UserNotFoundException("User not found with id " + vehicleDto.getUserId()));


		/**
		 * checking whether Maintenance List is present or not
		 */
		List<Maintenance> maintenances = new ArrayList<>();


		if (vehicleDto.getMaintenances() != null)
			if(!vehicleDto.getMaintenances().isEmpty()) {
			maintenances = vehicleDto.getMaintenances().stream().map(id -> maintenanceReposistory.findById(id)
					.orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found with id " + id))).toList();
		}

		Vehicle vehicle = vehicleMapper.toEntity(vehicleDto, driver, user, maintenances);
		vehicleRepository.save(vehicle);
		log.info("Exiting add Vehicle VehicleServiceImpl");
	}

	/**
	 * show Vehicles
	 */

	@Override
	public Page<VehicleDto> showVehicles(Pageable pageable) {
		log.info("Entering showVehicles VehicleServiceImpl");
		Page<Vehicle> vehiclePage = vehicleRepository.findAll(pageable);
		Page<VehicleDto> dtoPage = vehiclePage.map(vehicleMapper::toDto);
		log.info("Exiting showVehicles VehicleServiceImpl");
		return dtoPage;
	}

	/**
	 *  Delete Vehicle
	 */

	@Override
	public void deleteVehicle(Integer id) {
		log.info("Entering deleteVehicle VehicleServiceImpl");
		if(!vehicleRepository.existsById(id))
		{
			throw new VehicleNotFoundException("Vehicle with id " +id + " is not present");
		}


        vehicleRepository.findById(id).orElseThrow(()-> new VehicleNotFoundException("Vehicle not found"));
        throw new VehicleDeletionException("Vehicle cannot be deleted because it is linked with driver ");

    }

	@Override
	public void editVehicle(@Valid VehicleDto vehicleDto) {

		Driver driver = null;
		if (vehicleDto.getDriverId() != null) {
			driver = driverRepository.findById(vehicleDto.getDriverId())
					.orElseThrow(() -> new RuntimeException("Driver not found with id " + vehicleDto.getDriverId()));
		}

		User user = userRepository.findById(vehicleDto.getUserId())
				.orElseThrow(() -> new RuntimeException("User not found with id " + vehicleDto.getUserId()));

		List<Maintenance> maintenances = new ArrayList<>();
		if (vehicleDto.getMaintenances() != null && !vehicleDto.getMaintenances().isEmpty()) {
			maintenances = vehicleDto.getMaintenances().stream().map(id -> maintenanceReposistory.findById(id)
					.orElseThrow(() -> new RuntimeException("Maintenance not found with id " + id))).toList();
		}

		Vehicle vehicle = vehicleMapper.toEntity(vehicleDto, driver, user, maintenances);

		vehicleRepository.updateVehicle(vehicle.getVehicleId(), vehicle.getVehicleNo(), vehicle.getVehicleMake(),
				vehicleDto.getVehicleModel(), vehicle.getVehiclePurchaseYear(), vehicle.getUser(),
				vehicle.getVehicleMileage(), vehicle.getVehicleInsuranceExpiryDate());

		log.info("Exitng deleteVehicle VehicleServiceImpl");
	}



}

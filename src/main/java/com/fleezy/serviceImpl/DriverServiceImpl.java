package com.fleezy.serviceImpl;

import com.fleezy.exceptionhandler.*;
import com.fleezy.mapper.DriverMapper;
import com.fleezy.service.DriverService;

import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import com.fleezy.dto.DriverDto;
import com.fleezy.entity.Driver;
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
@Transactional(rollbackFor = Throwable.class)
@Slf4j
public class DriverServiceImpl implements DriverService {

	private final DriverReposistory driverReposistory;
	private final VehicleRepository vehicleRepository;
	private final UserRepository userRepository;
	private final DriverMapper driverMapper;

	public DriverServiceImpl(DriverReposistory driverReposistory, VehicleRepository vehicleRepository,
		UserRepository userRepository, DriverMapper driverMapper) {
		this.driverReposistory = driverReposistory;
		this.vehicleRepository = vehicleRepository;
		this.userRepository = userRepository;
		this.driverMapper = driverMapper;
	}

	/**
	 * add Driver
	 */
	@Override
	public void addDriver(@NotNull DriverDto driverDto) {
     log.info("Entering add Driver Method (DriverServiceImpl) ");

		/**
		 * checking whether user is present or not
		 */
		User user = null;
		if (driverDto.getUserId() != null) {
			user = userRepository.findById(driverDto.getUserId()).orElseThrow(() -> new UserNotFoundException(
							"FleetManager with id " + driverDto.getUserId() + " not found"));
		}

		/**
		 * checking whether vehicle is present or not
		 */
		Vehicle vehicle = null;
		if (driverDto.getVehicleId() != null) {vehicle = vehicleRepository.findById(driverDto.getVehicleId())
					.orElseThrow(() -> new VehicleNotFoundException(
							"Vehicle with id " + driverDto.getVehicleId() + " not found"));
		}

		/**
		 * checking wheather driver is already present in the db
		 */
		if (user != null && driverReposistory.existsByUser(user)) {
			throw new DriverAlreadyPresentException(
					"Driver is already present for user with id " + driverDto.getUserId()
			);
		}

		Driver driver = driverMapper.toEntity(driverDto);
		driver.setUser(user);
		driver.setVehicle(vehicle);

		driverReposistory.save(driver);

		log.info("Exiting add Doctor (DoctorServiceImpl) ");
	}

	/**
	 * show Drivers
	 */

	@Override
	public Page<DriverDto> showDrivers(Pageable pageable) {
		log.info("Entering in showDrivers (DriverServiceImpl)");
		Page<Driver> driversPage = driverReposistory.findAll(pageable);
		Page<DriverDto> dtoPage = driversPage.map(driverMapper::toDto);
		log.info("Exiting from showDrivers (DriverServiceImpl)");
		return dtoPage;
	}

	/**
	 * delete Driver
	 */
	@Override
	public void deleteDriver(Integer id) {

		log.info("Entering in deleteDriver Method (DriverServiceImpl)");

		/**
		 * checking whether driver is present or not
		 */
		boolean isDriverIdExist = driverReposistory.existsById(id);
		if (!isDriverIdExist) {
			throw new DriverNotFoundException("Driver with id " + id +" is not Present ");
		}

		Driver driver = driverReposistory.findById(id).get();

		/**
		 * checking whether driver is already assigned with a vehicle
		 */
		if (driver.getVehicle() != null) {
			throw new DriverDeletionException("Cannot delete driver assigned to vehicle with id "
					+ driver.getVehicle().getVehicleId());
		}

		driverReposistory.deleteById(id);
		log.info("Exiting in deleteDriver Method (DriverServiceImpl)");
	}

	/**
	 * edit Driver
	 * @param driverDto
	 */
	@Override
	public void editDriver(@Valid DriverDto driverDto){
		log.info("Entering in editDriver Method (DriverServiceImpl)");

		/**
		 * checking whether Driver is present or not
		 */
		if (driverDto.getDriverId() == null) {
				throw new RuntimeException("Driver ID must not be null");
			}

		/**
		 * checking whether driver and fleet manager is present ot not
		 */
		Driver existingDriver = driverReposistory.findById(driverDto.getDriverId())
					.orElseThrow(() -> new DriverNotFoundException(
							"Driver  not found"));

			// Fetch user if provided
			User user = null;
			if (driverDto.getUserId() != null) {
				user = userRepository.findById(driverDto.getUserId())
						.orElseThrow(() -> new UserNotFoundException(
								"FleetManager not found"));
			}

		/**
		 *checking vehicle is present or not
		 */
		Vehicle vehicle = null;
			if (driverDto.getVehicleId() != null) {
				vehicle = vehicleRepository.findById(driverDto.getVehicleId())
						.orElseThrow(() -> new VehicleNotFoundException(
								"Vehicle with id " + driverDto.getVehicleId() + " not found"));
			}


			Driver updatedDriver = driverMapper.toEntity(driverDto);
			updatedDriver.setUser(user);
			updatedDriver.setVehicle(vehicle);
			updatedDriver.setDriverId(existingDriver.getDriverId()); // ensure ID is correct


			driverReposistory.save(updatedDriver);
		log.info("Exiting in editDriver Method (DriverServiceImpl)");

		}

}

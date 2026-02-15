package com.fleezy.serviceImpl;

import com.fleezy.exceptionhandler.FuelNotFoundException;
import com.fleezy.mapper.FuelMapper;
import com.fleezy.service.FuelService;

import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

import com.fleezy.dto.FuelDto;
import com.fleezy.entity.Driver;
import com.fleezy.entity.Fuel;
import com.fleezy.entity.Vehicle;
import com.fleezy.reposistory.DriverReposistory;
import com.fleezy.reposistory.FuelRepository;
import com.fleezy.reposistory.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(rollbackFor = Throwable.class)
@Slf4j
public class FuelServiceImpl implements FuelService {

	private final FuelRepository fuelRepository;
	private final VehicleRepository vehicleRepository;
	private final FuelMapper fuelMapper;
	private final DriverReposistory driverReposistory;

	public FuelServiceImpl(FuelRepository fuelRepository, VehicleRepository vehicleRepository,
			DriverReposistory driverReposistory, FuelMapper fuelMapper) {
		this.fuelRepository = fuelRepository;
		this.vehicleRepository = vehicleRepository;
		this.driverReposistory = driverReposistory;
		this.fuelMapper = fuelMapper;
	}

	/**
	 * add fuel
	 */

	@Override
	public void addFuels(@NotNull FuelDto fuelDto) {
     log.info("Entering Fuel Metod (FuelServiceImpl)");
		/**
		 * checking vehicle is present or not
		 */
		Vehicle vehicle = vehicleRepository.findById(fuelDto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));

		/**
		 * checking driver is present or not
		 */
		if (fuelDto.getDriverId() == null) {
			throw new RuntimeException("Driver not found");
		}

		Driver driver = driverReposistory.findById(fuelDto.getDriverId())
				.orElseThrow(() -> new RuntimeException("Driver not found"));


		/**
		 * checking whether vehicle is assigned to the correct vehicle
		 */
		Driver assignedDriver = vehicle.getDriver();
		if (assignedDriver == null) {
			throw new RuntimeException("This vehicle does not have a driver assigned");
		}

		if (!assignedDriver.getDriverId().equals(driver.getDriverId())) {
			throw new RuntimeException("The vehicle and driver does not have any matching");
		}


		Fuel fuel = fuelMapper.toEntity(fuelDto);
		fuel.setVehicle(vehicle);
		fuel.setDriver(driver);

		fuelRepository.save(fuel);
		log.info("Exising add Fuel method (FuelService Impl )");
	}

	/**
	 * show fuels
	 */
	@Override
	public Page<FuelDto> showFuels(Pageable pageable) {
		log.info("Entering showFuels method (FuelServiceImpl)");
		Page<Fuel> fuelsPage = fuelRepository.findAll(pageable);
		Page<FuelDto> dtoPage = fuelsPage.map(fuelMapper::toDto);
		log.info("Exiting showFuels method (FuelServiceImpl)");
		return dtoPage;
	}

	/**
	 * delete fuel
	 */
	@Override
	public void deleteFuel(Integer id) {
		log.info("Entering deleteFuel FuelServiceImpl");
		/**
		 * checking fuel is present or not
		 */
		if(!fuelRepository.existsById(id)) {
			throw new FuelNotFoundException("Fuel not found");
		}
		fuelRepository.deleteById(id);

		log.info("Exiting deleteFuel FuelServiceImpl");
	}

	/**
	 * edit fuel
	 */

	@Override
	public void editFuel(@Valid @NotNull FuelDto fuelDto) {
		log.info("Entering editFuel FuelServiceImpl");
		/**
		 * checking fuel is present or not
		 */
		if(!fuelRepository.existsById(fuelDto.getFuelId())) {
			throw new FuelNotFoundException("Fuel not found");
		}

		Fuel fuel = fuelMapper.toEntity(fuelDto);
		fuelRepository.updateFuel(fuel.getFuelId(), fuel.getFuelRefillDate(), fuel.getFuelQuantity(), fuel.getCost(),
				fuel.getFuelType());
		log.info("Exiting exitFuelImpl");
	}

}

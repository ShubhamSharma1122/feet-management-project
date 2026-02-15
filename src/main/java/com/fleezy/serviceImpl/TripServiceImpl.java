package com.fleezy.serviceImpl;


import com.fleezy.entity.Driver;
import com.fleezy.entity.Vehicle;
import com.fleezy.mapper.TripMapper;
import com.fleezy.service.TripService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleezy.dto.TripDto;
import com.fleezy.entity.Trip;
import com.fleezy.reposistory.DriverReposistory;
import com.fleezy.reposistory.TripRepository;
import com.fleezy.reposistory.VehicleRepository;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@Slf4j
@Transactional(rollbackFor = Throwable.class)
public class TripServiceImpl implements TripService {
	private final TripRepository tripRepository;
	private final VehicleRepository vehicleRepository;
	private final DriverReposistory driverReposistory;
	private final TripMapper tripMapper;

	public TripServiceImpl(TripRepository tripRepository, VehicleRepository vehicleRepository,
			DriverReposistory driverReposistory, TripMapper tripMapper) {
		this.tripRepository = tripRepository;
		this.vehicleRepository = vehicleRepository;
		this.driverReposistory = driverReposistory;
		this.tripMapper = tripMapper;
	}

	/**
	 * add Trip
	 */
	@Override
	public void addTrip(@Valid @RequestBody @NotNull TripDto tripDto) {
		log.info("Entering addTrip TripServiceImpl");
		/**
		 * chcecking whether driver is present
		 */
		Driver driver = driverReposistory.findById(tripDto.getDriverId())
				.orElseThrow(() -> new RuntimeException("Driver not found"));

		/**
		 * checking whether vehicle is present
		 */
		Vehicle vehicle = vehicleRepository.findById(tripDto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));

		Trip trip = tripMapper.tripDtoToEntity(tripDto, vehicle, driver);
		tripRepository.save(trip);
		log.info(" Exiting addTrip TripServiceImpl");
	}

	/**
	 * show Trips
	 */

	@Override
	public Page<TripDto> showTrips(Pageable pageable) {
		log.info("Entering showTrips TripServiceImpl");
		Page<Trip> tripPage = tripRepository.findAll(pageable);
		Page<TripDto> dtoPage = tripPage.map(tripMapper::tripEntityToDto);
		log.info("Exiting showTrips TripServiceImpl");
		return dtoPage;
	}

	/**
	 * delete Trip
	 */
	@Override
	public void deleteTrip(Integer id) {
		log.info("Entering deleteTrip TripServiceImpl");
		if(!tripRepository.existsById(id))
		{
			throw new RuntimeException("Trip Not Found");
		}
		tripRepository.deleteById(id);
		log.info(" Exiting deleteTrip TripServiceImpl");
	}

	/**
	 * edit Trip
	 */

	@Override
	public void editTrip(TripDto tripDto) {
    log.info("Entering editTrip Method TripServiceImpl");
		/**
		 * checking driver is present
		 */
		Driver driver = driverReposistory.findById(tripDto.getDriverId())
				.orElseThrow(() -> new RuntimeException("Driver not found"));

		/**
		 * checking vehicle is present
		 */
		Vehicle vehicle = vehicleRepository.findById(tripDto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));

		Trip trip = tripMapper.tripDtoToEntity(tripDto, vehicle, driver);

		tripRepository.updateTrip(trip.getTripId(), trip.getStartLocation(), trip.getEndLocation(),
				trip.getTotalDistance(), trip.getStartDate(), trip.getEndDate(), trip.getTripStatus());

		log.info(" Exiting editTrip Method TripServiceImpl");
	}

}

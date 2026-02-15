package com.fleezy.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fleezy.dto.VehicleDto;
import com.fleezy.service.VehicleService;

import jakarta.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/vehicle")
public class VehicleController {

	@Autowired
	private VehicleService vehicleService;

	/**
	 * add Vehicle
	 */
	@PostMapping("/addVehicle")
	public ResponseEntity<String> addVehicle(@Valid @RequestBody VehicleDto vehicleDto) {
		log.info("Entering addVehicle VehicleController");
		vehicleService.addVehicle(vehicleDto);
		log.info("Exiting addVehicle VehicleController");
		return new ResponseEntity<>("Vehicle is added", HttpStatus.OK);
	}

	/**
	 * get Vehicles
	 */
	@GetMapping("/getVehicles/{page}/{element}")
	public ResponseEntity<Page<VehicleDto>> getVehicles(@PathVariable Integer page, @PathVariable Integer element) {
		log.info("Entering getVehicles VehicleController");
		Pageable pageable = PageRequest.of(page, element);
		Page<VehicleDto> vehicles = vehicleService.showVehicles(pageable);
		log.info("Exiting getVehicles VehicleController");
		return new ResponseEntity<>(vehicles, HttpStatus.OK);
	}

	/**
	 * delete Vehicle
	 */
	@DeleteMapping("/deleteVehicle/{vehicleId}")
	public ResponseEntity<String> deleteVehicle(@PathVariable Integer vehicleId) {
		log.info("Entering deleteVehicle VehicleController");
		vehicleService.deleteVehicle(vehicleId);
		log.info("Exiting deleteVehicle VehicleController");
		return new ResponseEntity<>("Vehicle is deleted", HttpStatus.OK);

	}

	/**
	 * Edit Vehicle
	 */
	@PutMapping("/editVehicle")
	public ResponseEntity<String> editVehicle(@Valid @RequestBody VehicleDto vehicleDto) {
		log.info("Entering editVehicle VehicleController");
		vehicleService.editVehicle(vehicleDto);
		log.info("Exiting editVehicle VehicleController");
		return new ResponseEntity<>("Vehicle is edited", HttpStatus.OK);
	}

}

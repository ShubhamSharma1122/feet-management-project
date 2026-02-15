package com.fleezy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fleezy.dto.DriverDto;
import com.fleezy.service.DriverService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/driver")
public class DriverController {

	@Autowired
	private DriverService driverService;

	/**
	 * add Driver
	 */
	@PostMapping("/addDriver/")
	public ResponseEntity<?> AddDriver(@Valid @RequestBody DriverDto driverDto) {
		log.info("Entering add Driver DriverController");

		driverService.addDriver(driverDto);
		log.info("Exiting add Driver DriverController");
		return new ResponseEntity<>("Driver is added", HttpStatus.OK);
	}

	/**
	 * getDrivers
	 */
	@GetMapping("/getDrivers/{page}/{element}")
	public ResponseEntity<?> getDrivers(@PathVariable Integer page, @PathVariable Integer element) {
		log.info("Entering get Driver DriverController");
		Pageable pageable = PageRequest.of(page, element);
		Page<DriverDto> drivers = driverService.showDrivers(pageable);
		log.info("Exiting get Driver DriverController");
		return new ResponseEntity<>(drivers, HttpStatus.OK);

	}

	/**
	 * delete Driver
	 */
	@DeleteMapping("/deleteDriver/{driverId}")
	public ResponseEntity<?> deleteDriver(@PathVariable Integer driverId) {
		log.info("Entering deleteDriver DriverController");
		driverService.deleteDriver(driverId);
		log.info("Exiting deleteDriver DriverController");
		return new ResponseEntity<>("Driver is deleted", HttpStatus.OK);
	}

	/**
	 * editDriver
	 */
	@PutMapping("editDriver")
	public ResponseEntity<?> editDriver(@Valid @RequestBody DriverDto driverDto) {
		log.info("Entering editDriver DriverController");
		driverService.editDriver(driverDto);
		log.info("Exiting editDriver DriverController");
		return new ResponseEntity<>("Driver is edited", HttpStatus.OK);
	}

	@GetMapping("/welcome")
	public String welcome() {
		return "welcome to fleet management";
	}

}

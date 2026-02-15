package com.fleezy.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fleezy.dto.FuelDto;
import com.fleezy.service.FuelService;
import jakarta.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/fuel")
public class FuelController {

	@Autowired
	FuelService fuelService;

	/**
	 * get fuels
	 */
	@GetMapping("/getFuels/{page}/{element}")
	public ResponseEntity<Page<FuelDto>> showUsers(@PathVariable Integer page, @PathVariable Integer element) {
		log.info("Entering getFuel FuelController");
		Pageable pageable = PageRequest.of(page,element);
		Page<FuelDto> users = fuelService.showFuels(pageable);
		log.info("Entering getFuel FuelController");
		return new ResponseEntity<>(users, HttpStatus.OK);
	}

	/**
	 * add fuel
	 */
	@PostMapping("/addFuel")
	public ResponseEntity<String> addFuel(@Valid @RequestBody FuelDto fuelDto) {
		log.info("Entering addFuel FuelController");
		fuelService.addFuels(fuelDto);
		log.info("Exiting addFuel FuelController");

		return new ResponseEntity<>("The Fuel is added ", HttpStatus.OK);
	}

	/**
	 * delete fuel
	 */
	@DeleteMapping("/deleteFuel/{id}")
	public ResponseEntity<String> deleteFuel(@PathVariable Integer id) {
		log.info("Entering deleteFuel FuelController");
		fuelService.deleteFuel(id);
		log.info("Exiting deleteFuel FuelController");
		return new ResponseEntity<>("The Fuel " + id + " is deleted", HttpStatus.OK);
	}

	/**
	 * edit user
	 */
	@PutMapping("/editFuel")
	public ResponseEntity<String> editFuel(@Valid @RequestBody FuelDto fuelDto) {
		log.info("Entering editFuel FuelController");
		fuelService.editFuel(fuelDto);
		log.info("Exiting editFuel FuelController");
		return new ResponseEntity<>("The Fuel " + fuelDto.getFuelId() + " is edited", HttpStatus.OK);
	}

}

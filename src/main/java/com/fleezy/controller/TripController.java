package com.fleezy.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fleezy.dto.TripDto;
import com.fleezy.service.TripService;

import jakarta.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/trip")
public class TripController {

	@Autowired
	TripService tripService;

	/**
	 * get Trips
	 */
	@GetMapping("/getTrips/{page}/{element}")
	public ResponseEntity<Page<TripDto>> showTrips(@PathVariable Integer page, @PathVariable Integer element) {
		log.info("Entering showTrips Trip Controller");
		Pageable pageable = PageRequest.of(page,element);
		Page<TripDto> users = tripService.showTrips(pageable);
		log.info("Exiting showTrips Trip Controller");
		return new ResponseEntity<>(users, HttpStatus.OK);
	}

	/**
	 * add Trip
	 */
	@PostMapping("/addTrip")
	public ResponseEntity<String> addTrip(@Valid @RequestBody TripDto tripDto) {
		log.info("Entering addTrip Trip Controller");
		tripService.addTrip(tripDto);
		log.info("Exiting addTrip Trip Controller");
		return new ResponseEntity<>(
				"The Trip from " + tripDto.getStartLocation() + " to " + tripDto.getEndLocation() + " is added ",
				HttpStatus.OK);
	}

	/**
	 * delete Trip
	 */
	@DeleteMapping("/deleteTrip/{tripId}")
	public ResponseEntity<String> deleteTrip(@PathVariable Integer tripId) {
		log.info("Entering deleteTrip Trip Controller");
		tripService.deleteTrip(tripId);
		log.info("Entering deleteTrip Trip Controller");
		return new ResponseEntity<>("The Trip with id  " + tripId + " is deleted", HttpStatus.OK);
	}

	/**
	 * edit editTrip
	 */
	@PutMapping("/editTrip")
	public ResponseEntity<String> editTrip(@Valid @RequestBody TripDto tripDto) {
		log.info("Entering editTrip Trip Controller");
		tripService.editTrip(tripDto);
		log.info("Entering editTrip Trip Controller");
		return new ResponseEntity<>("The Trip with id  " + tripDto.getTripId() + " is edited", HttpStatus.OK);
	}

}

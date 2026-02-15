package com.fleezy.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fleezy.dto.MaintenanceDto;
import com.fleezy.service.MaintenanceService;
import com.fleezy.service.UserService;

import jakarta.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/maintenance")
public class MaintenanceController {

	@Autowired
	UserService userService;

	@Autowired
	MaintenanceService maintenanceService;

	/**
	 * get Maintenance
	 */
	@GetMapping("/getMaintenances/{page}/{element}")
	public ResponseEntity<Page<MaintenanceDto>> getMaintenances(@PathVariable Integer page,
			@PathVariable Integer element) {
		log.info("Entering getMaintenances Maintenance Controller");
		Pageable pageable = PageRequest.of(page, element);
		Page<MaintenanceDto> maintenances = maintenanceService.showMaintenances(pageable);
		log.info("Entering getMaintenances Maintenance Controller");
		return new ResponseEntity<>(maintenances, HttpStatus.OK);
	}

	/**
	 * add Maintenance
	 */
	@PostMapping("/addMaintenance")
	public ResponseEntity<String> addMaintenance(@Valid @RequestBody MaintenanceDto maintenanceDto) {
		log.info("Entering addMaintenance Maintenance Controller");
		maintenanceService.addMaintenance(maintenanceDto);
		log.info("Entering addMaintenance Maintenance Controller");
		return new ResponseEntity<>("The Maintenance  is added ", HttpStatus.OK);
	}

	/**
	 * delete Maintenance
	 */
	@DeleteMapping("/deleteMaintenance/{id}")
	public ResponseEntity<String> deleteMaintenance(@PathVariable Integer id) {
		log.info("Entering deleteMaintenance Maintenance Controller");
		userService.deleteUser(id);
		log.info("Exiting deleteMaintenance Maintenance Controller");
		return new ResponseEntity<>("The User " + id + " is deleted", HttpStatus.OK);
	}

	/**
	 * edit Maintenance
	 */
	@PutMapping("/editMaintenance")
	public ResponseEntity<String> editUser(@Valid @RequestBody MaintenanceDto maintenanceDto) {
		log.info("Entering editUser Maintenance Controller");
		maintenanceService.editMaintenance(maintenanceDto);
		log.info("Exiting editUser Maintenance Controller");
		return new ResponseEntity<>("The Maintenance id  " + maintenanceDto.getMaintenanceId() + " is edited",
				HttpStatus.OK);
	}

}

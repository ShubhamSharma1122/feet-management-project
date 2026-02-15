package com.fleezy.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fleezy.dto.IncidentDto;
import com.fleezy.service.IncidentService;

import jakarta.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/incident")
public class IncidentController {

	@Autowired
	IncidentService incidentService;

	/**
	 * get Incidents
	 */
	@GetMapping("/getIncidents/{page}/{element}")
	public ResponseEntity<Page<IncidentDto>> showIncidents(@PathVariable Integer page, @PathVariable Integer element) {
		log.info("Entering showIncidents Incident Controller");
		Pageable pageable = PageRequest.of(page, element);
		Page<IncidentDto> incidents = incidentService.showIncidents(pageable);
		log.info("Exiting showIncidents Incident Controller");
		return new ResponseEntity<>(incidents, HttpStatus.OK);
	}

	/**
	 * add Incident
	 */
	@PostMapping("/addIncident")
	public ResponseEntity<String> addIncident(@Valid @RequestBody IncidentDto incidentDto) {
		log.info("Entering addIncident Incident Controller");
		incidentService.addIncident(incidentDto);
		log.info("Entering addIncident Incident Controller");
		return new ResponseEntity<>("The Incident is added ", HttpStatus.OK);
	}

	/**
	 * delete Incident
	 */
	public ResponseEntity<String> deleteIncident(@PathVariable Integer id) {
		log.info("Entering deleteIncident Incident Controller");
		incidentService.deleteIncident(id);
		log.info("Entering deleteIncident Incident Controller");
		return new ResponseEntity<>("The Incident " + id + " is deleted", HttpStatus.OK);
	}

	/**
	 * edit Incident
	 */
	@PutMapping("/editIncident")
	public ResponseEntity<String> editIncident(@Valid @RequestBody IncidentDto incidentDto) {
		log.info("Entering editIncident Incident Controller");
		incidentService.editIncident(incidentDto);
		log.info("Entering editIncident Incident Controller");
		return new ResponseEntity<>("The Incident is edited ", HttpStatus.OK);
	}

}

package com.fleezy.controller;

import com.fleezy.dto.PageDto;
import com.fleezy.reponsehandler.ResponseHandler;
import com.fleezy.service.UserService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.fleezy.dto.UserDto;

import jakarta.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	/**
	 * get users
	 */
	@GetMapping("/getUsers/{page}/{element}")
	public ResponseEntity<PageDto<UserDto>> showUsers(@PathVariable Integer page, @PathVariable Integer element) {
		log.info("Entering showUsers User Controller");
		Pageable pageable = PageRequest.of(page, element);
		Page<UserDto> users = userService.showUsers(pageable);

		log.info("Exiting showUsers User Controller");

		return ResponseHandler.generatePagedResponse(users, "user.list.message");
	}

	/**
	 * add user
	 */
	@PostMapping("/addUser")
	public ResponseEntity<String> addUser(@Valid @RequestBody UserDto userDto, BindingResult result) {
		log.info("Entering addUser User Controller");
		userService.addUser(userDto);
		log.info("Exiting addUser User Controller");
		return new ResponseEntity<>("The User " + userDto.getUserName() + " is added ", HttpStatus.OK);
	}

	/**
	 * delete user
	 */
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
		log.info("Entering deleteUser User Controller");
		userService.deleteUser(id);
		log.info("Exiting deleteUser User Controller");
		return new ResponseEntity<>("The User " + id + " is deleted", HttpStatus.OK);
	}

	/**
	 * edit user
	 */
	@PutMapping("/editUser")
	public ResponseEntity<String> editUser(@Valid @RequestBody UserDto userDto) {
		log.info("Entering editUser User Controller");
		userService.editUser(userDto);
		log.info("Exiting editUser User Controller");
		return new ResponseEntity<>("The User of id " + userDto.getUserId() + " is edited", HttpStatus.OK);
	}

}

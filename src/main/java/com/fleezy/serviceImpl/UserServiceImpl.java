package com.fleezy.serviceImpl;


import com.fleezy.exceptionhandler.UserNotFoundException;
import com.fleezy.mapper.UserMapper;
import com.fleezy.service.UserService;

import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleezy.dto.UserDto;
import com.fleezy.entity.User;
import com.fleezy.reposistory.UserRepository;

@Service
@Slf4j
@Transactional(rollbackFor = Throwable.class)
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}

	/**
	 * add User
	 */
	@Override
	public void addUser(@NotNull UserDto userDto) {
		log.info("Entering addUser method UserServiceImpl");
		
		User user = userMapper.userDtoToUserEntity(userDto);
		
		boolean isUserIdExist = false;
		
		if(user.getUserId() != null)
		{
		isUserIdExist= userRepository.existsById(user.getUserId());
		}
		
		if (isUserIdExist) {
			throw new UserNotFoundException("User with "+ user.getUserId() +" is already present..");
		}

		userRepository.save(user);
		log.info("Exiting addUser method UserServiceImpl");
	}

	/**
	 * show User
	 */

	@Override
	public Page<UserDto> showUsers(Pageable pageable) {
		log.info("Entering showUsers method UserServiceImpl");

		Page<User> usersPage = userRepository.findAll(pageable);
		Page<UserDto> dtoPage = usersPage.map(userMapper::userEntityToUserDto);
		log.info("Exiting showUsers method UserServiceImpl");
		return dtoPage;
	}

	/**
	 * delete user
	 */
	@Override
	public void deleteUser(Integer id) {
		log.info("Entering deleteUser method UserServiceImpl");

		boolean isUserIdExist = userRepository.existsById(id);
		
		if (!isUserIdExist) {
			throw new UserNotFoundException("User with id " + id  + " is not present");
		}
		userRepository.deleteById(id);
		log.info("Entering deleteUser method UserServiceImpl");
	}

	/**
	 * edit user
	 */

	@Override
	public void editUser( UserDto userDto) {
		log.info("Entering editUser method UserServiceImpl");
		User user;
		user = userMapper.userDtoToUserEntity(userDto);
		boolean isUserIdExist = userRepository.existsById(user.getUserId());
		if (!isUserIdExist) {
			throw new UserNotFoundException("User with "+user.getUserId()+" is not present..");
		}

		userRepository.updateUser(user.getUserId(), user.getUserName(), user.getUserRole());
		log.info("Entering editUser method UserServiceImpl");
	}

}

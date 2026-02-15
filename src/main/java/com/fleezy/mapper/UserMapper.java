package com.fleezy.mapper;

import com.fleezy.dto.UserDto;
import com.fleezy.entity.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

	public UserDto userEntityToUserDto(User user) {
		UserDto userDto = new UserDto();
		BeanUtils.copyProperties(user, userDto);
		return userDto;
	}

	public User userDtoToUserEntity(UserDto userDto) {
		User user = new User();
		user.setUserId(userDto.getUserId());
		user.setUserName(userDto.getUserName());
		user.setUserRole(userDto.getUserRole());
		return user;
	}

}

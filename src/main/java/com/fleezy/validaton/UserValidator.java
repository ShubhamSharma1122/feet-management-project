package com.fleezy.validaton;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.fleezy.dto.UserDto;
import com.fleezy.reposistory.UserRepository;

@Component
public class UserValidator implements Validator {

	private final UserRepository userRepository;

	UserValidator(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public boolean supports(Class<?> clazz) {
		return UserDto.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {

		UserDto userDto = (UserDto) target;
		Boolean isIdExist = userRepository.existsById(userDto.getUserId());
		if (isIdExist) {
			errors.reject("id already assigned to a user try again !!");
		}

	}

}

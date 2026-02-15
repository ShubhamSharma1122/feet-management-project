package com.fleezy.ServiceTests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.fleezy.constant.UserRoleType;
import com.fleezy.dto.UserDto;
import com.fleezy.entity.User;
import com.fleezy.mapper.UserMapper;
import com.fleezy.reposistory.UserRepository;
import com.fleezy.serviceImpl.UserServiceImpl;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class UserServiceImplTests {

	@Mock
	UserRepository userRepository;

	@Mock
	UserMapper userMapper;

	@InjectMocks
	UserServiceImpl userServiceImpl;

	private UserDto userDto;
	private UserDto userDto2;
	private User user;
	private User user2;

	@BeforeEach
	public void init() {

		user = new User(1, "Anant", UserRoleType.DRIVER);
		user2 = new User(2, "Anant", UserRoleType.DRIVER);

		userDto2 = new UserDto(2, "Anant", UserRoleType.DRIVER);
		userDto = new UserDto(1, "Anant", UserRoleType.DRIVER);
	}

	@Test
	public void testDeleteUser() {
		System.out.println(user);
		when(userRepository.findById(2)).thenReturn(Optional.ofNullable(user));
		assertAll(() -> userServiceImpl.deleteUser(2));
	}

	@Test
	void VendorService_UpdateVendor_ReturnVendorDto() {

		when(userRepository.findById(2)).thenReturn(Optional.ofNullable(user2));
		when(userRepository.save(any(User.class))).thenReturn(user2);
		when(userMapper.userEntityToUserDto(any(User.class))).thenReturn(userDto2);

		userServiceImpl.editUser(userDto);
		UserDto saveUserDto = userDto2;

		System.out.println(saveUserDto);
		assertThat(saveUserDto).isNotNull();
		assertThat(saveUserDto.getUserName()).isEqualTo(userDto2.getUserName());
		assertThat(saveUserDto.getUserRole()).isEqualTo(userDto2.getUserName());

	}

}

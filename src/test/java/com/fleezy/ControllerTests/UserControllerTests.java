package com.fleezy.ControllerTests;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fleezy.constant.UserRoleType;
import com.fleezy.dto.UserDto;
import com.fleezy.serviceImpl.UserServiceImpl;

@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
@WebMvcTest(controllers = UserControllerTests.class)
public class UserControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private UserServiceImpl userServiceImpl;

	@Autowired
	private ObjectMapper objectMapper;

	int userId = 10;
	private UserDto userDto;

	@BeforeEach
	public void init() {
		userDto = new UserDto(10, "Radha", UserRoleType.ADMINISTRATOR);
	}

	@Test
	public void testAddUser() throws Exception {

		String requestString = objectMapper.writeValueAsString(userDto);

		mockMvc.perform(post("/user/addUser").accept(MediaType.APPLICATION_JSON).content(requestString)).andDo(print())
				.andExpect(jsonPath("$.userName", is("Radha"))).andExpect(jsonPath("$").isNotEmpty());
	}

}

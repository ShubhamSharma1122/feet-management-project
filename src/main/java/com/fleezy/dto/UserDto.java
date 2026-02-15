package com.fleezy.dto;

import java.io.Serializable;

import com.fleezy.constant.UserRoleType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto implements Serializable {

	private static final long serialVersionUID = -5591300228095053990L;

	private Integer userId;

	@NotBlank(message = "{user.userName.notblank}")
	private String userName;

	@NotNull(message = "{user.userRole.notnull}")
	private UserRoleType userRole;


}

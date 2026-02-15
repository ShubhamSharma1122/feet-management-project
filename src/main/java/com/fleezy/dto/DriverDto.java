package com.fleezy.dto;

import java.io.Serializable;
import java.util.Date;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DriverDto implements Serializable {

	private static final long serialVersionUID = -4680405159020871657L;

	private Integer driverId;

	@NotNull(message = "{driver.userId.notnull}")
	private Integer userId;

	@NotBlank(message = "{driver.licenseNumber.notblank}")
	private String licenseNumber;

	@NotNull(message = "{driver.licenseExpiryDate.notnull}")
	private Date licenseExpiryDate;

	@NotBlank(message = "{driver.address.notblank}")
	private String address;

	@NotNull(message = "{driver.age.notnull}")
	private Integer age;

	private Integer vehicleId; // FK

	@NotBlank(message = "{driver.phoneNo.notblank}")
	private String phoneNo;

}

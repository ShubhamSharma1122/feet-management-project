package com.fleezy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
public class VehicleDto implements Serializable {

	private static final long serialVersionUID = -8707370751410882782L;

	private Integer vehicleId;

	@NotBlank( message = "{vehicle.vehicleNo.notblank}")
	private String vehicleNo;

	@NotBlank(message = "{vehicle.vehicleMake.notblank}" )
	private String vehicleMake;

	@NotBlank(message = "{vehicle.vehicleModel.notblank}")
	private String vehicleModel;

	@NotNull(message = "{vehicle.vehiclePurchaseYear.notnull}")
	private Integer vehiclePurchaseYear;

	@NotNull(message = "{vehicle.driverId.notnull}")
	private Integer driverId;

	@NotNull(message = "{vehicle.userId.notnull}")
	private Integer userId;

	@NotNull(message = "{vehicle.vehicleMileage.notnull}")
	@Positive(message = "{mileage.positive}")
	private Integer vehicleMileage;

	@NotBlank(message = "{vehicle.vehicleInsuranceExpiryDate.notblank}")
	private String vehicleInsuranceExpiryDate;

	private List<Integer> maintenances;

}
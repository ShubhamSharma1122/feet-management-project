package com.fleezy.dto;

import java.io.Serializable;
import java.time.LocalDate;
import com.fleezy.constant.FuelType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FuelDto implements Serializable {

	private static final long serialVersionUID = 8691389938554550157L;

	private Integer fuelId;

	@NotNull(message = "{fuel.vehicleId.notnull}")
	private Integer vehicleId;// fk

	@NotNull(message = "{fuel.driverId.notnull}")
	private Integer driverId; // fk

	@NotNull(message = "{fuel.fuelRefillDate.notnull}")
	private LocalDate fuelRefillDate;

	@NotNull(message = "{fuel.fuelQuantity.notnull}")
	private Double fuelQuantity;

	@NotNull(message = "{fuel.cost.notnull}")
	private Double cost;

	@NotNull(message = "{fuel.fuelType.notnull}")
	private FuelType fuelType;

}

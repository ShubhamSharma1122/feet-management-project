package com.fleezy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
public class MaintenanceDto implements Serializable {

	private static final long serialVersionUID = 8669234917378733309L;

	private Integer maintenanceId;

	@NotNull(message = "{maintenance.vehicleId.notnull}")
	private Integer vehicleId; // fk

	@NotNull(message = "{maintenance.serviceDate.notnull}")
	private LocalDate serviceDate;

	@NotBlank(message = "{maintenance.description.notblank}")
	private String description;

	@NotNull(message = "{maintenance.cost.notnull}")
	private Double cost;

	@NotNull(message = "{maintenance.serviceProvider.notnull}")
	private String serviceProvider;

}

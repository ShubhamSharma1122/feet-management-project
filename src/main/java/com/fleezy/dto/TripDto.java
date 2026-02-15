package com.fleezy.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fleezy.constant.TripStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TripDto implements Serializable {

	private static final long serialVersionUID = 1248015658878719409L;

	private Integer tripId;

	@NotNull(message = "{trip.vehicleId.notnull}")
	private Integer vehicleId; // fk

	@NotNull(message = "{trip.driverId.notnull}")
	private Integer driverId; // fk

	@NotNull(message = "{trip.startLocation.notnull}")
	private String startLocation;

	@NotNull(message = "{trip.endLocation.notnull}")
	private String endLocation;

	@NotNull(message = "{trip.totalDistance.notnull}")
	private Integer totalDistance;

	@NotNull(message = "{trip.startDate.notnull}")
	private LocalDateTime startDate;

	@NotNull(message = "{trip.endDate.notnull}")
	private LocalDateTime endDate;

	@NotNull(message = "{trip.tripStatus.notnull}")
	private TripStatus tripStatus;

}

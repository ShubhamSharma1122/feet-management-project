package com.fleezy.entity;

import com.fleezy.constant.TripStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "trips")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class Trip extends CommonModel {

	private static final long serialVersionUID = 2125752176595473815L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "trip_id", nullable = false)
	private Integer tripId;

	@ManyToOne
	private Vehicle vehicle; // fk

	@ManyToOne
	private Driver driver; // fk

	@Column(name = "start_location", nullable = false)
	private String startLocation;

	@Column(name = "end_location", nullable = false)
	private String endLocation;

	@Column(name = "total_distance", nullable = false)
	private Integer totalDistance;

	@Column(name = "start_date", nullable = false)
	private LocalDateTime startDate;

	@Column(name = "end_date", nullable = false)
	private LocalDateTime endDate;

	@Column(name = "trip_status", nullable = false)
	@Enumerated(EnumType.STRING)
	private TripStatus tripStatus;

}

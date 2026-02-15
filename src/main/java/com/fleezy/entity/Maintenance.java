package com.fleezy.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "maintenances")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor

public class Maintenance extends CommonModel {

	private static final long serialVersionUID = -5032645874851955581L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "maintenance_id", nullable = false)
	private Integer maintenanceId;

	@ManyToOne
	@JoinColumn(name = "vehicle_id", nullable = false)
	private Vehicle vehicle; // fk

	@Column(name = "service_date", nullable = false)
	private LocalDate serviceDate;

	@Column(name = "description", nullable = false)
	private String description;

	@Column(name = "maintenance_cost", nullable = false)
	private Double cost;

	@Column(name = "service_provider", nullable = false)
	private String serviceProvider;
}

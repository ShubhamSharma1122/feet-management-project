package com.fleezy.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "vehicles")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class Vehicle extends CommonModel {

	private static final long serialVersionUID = 634658483324252454L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "vehicle_Id", nullable = false)
	private int vehicleId;

	@Column(name = "vehicle_No", nullable = false)
	private String vehicleNo;

	@Column(name = "vehicle_make", nullable = false)
	private String vehicleMake;

	@Column(name = "vehicle_model", nullable = false)
	private String vehicleModel;

	@Column(name = "vehicle_purchase_year", nullable = false)
	private int vehiclePurchaseYear;

	@OneToOne(mappedBy = "vehicle")
	private Driver driver;

	@JoinColumn(name = "fleet_manager_id", nullable = false)
	@OneToOne
	private User user; // fk

	@Column(name = "vehicleMileage", nullable = false)
	private int vehicleMileage;

	@Column(name = "vehicle_insurance_expiry_date", nullable = false)
	private String vehicleInsuranceExpiryDate;

	@OneToMany(mappedBy = "vehicle")
	@Column(name = "maintenance_records")
	private List<Maintenance> vehicleMaintenanceRecords; // fk

}

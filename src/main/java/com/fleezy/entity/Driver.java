package com.fleezy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Table(name = "drivers")
@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class Driver extends CommonModel {

	private static final long serialVersionUID = 5077945964340388187L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "driver_id", nullable = false)
	private Integer driverId; //fk

	@ManyToOne // one driver - one user //foreign key
	@JoinColumn(name = "fleet_manger_id")
	private User user;

	@Column(name = "driver_license_number", nullable = false)
	private String licenseNumber;

	@Column(name = "driver_license_expiry_date", nullable = false)
	private Date licenseExpiryDate;

	@Column(name = "driver_address", nullable = false)
	private String address;

	@Column(name = "driver_age", nullable = false)
	private Integer age;

	@OneToOne(optional = true,orphanRemoval = false)
	@JoinColumn(name = "vehicle_id", unique = true,nullable = true)
	private Vehicle vehicle; // FK

	@Column(name = "driver_phone_number", nullable = false)
	private String phoneNo;

}

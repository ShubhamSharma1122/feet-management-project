package com.fleezy.entity;

import com.fleezy.constant.FuelType;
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

import java.time.LocalDate;

@Entity
@Table(name = "fuels")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class Fuel extends CommonModel {

	private static final long serialVersionUID = -1783684315162277600L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "fuel_id", nullable = false)
	private Integer fuelId;

	@ManyToOne
	private Vehicle vehicle;// fk

	@ManyToOne
	private Driver driver; // fk

	@Column(name = "fuel_refill_date", nullable = false)
	private LocalDate fuelRefillDate;

	@Column(name = "fuel_quantity", nullable = false)
	private Double fuelQuantity;

	@Column(name = "fuel_cost", nullable = false)
	private Double cost;

	@Column(name = "fuel_type", nullable = false)
	@Enumerated(EnumType.STRING)
	private FuelType fuelType;

}

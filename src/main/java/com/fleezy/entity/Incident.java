package com.fleezy.entity;

import java.time.LocalDate;

import com.fleezy.constant.InsuranceStatusType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "incidents")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class Incident extends CommonModel {

	private static final long serialVersionUID = -5931571857360609252L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "incident_id")
	private Integer incidentId;

	@ManyToOne
	private Vehicle vehicle; // fk

	@ManyToOne
	private Driver driver;

	@JoinColumn(name = "fleet_manager_id")
	@ManyToOne
	private User user;

	@Column(name = "incident_date")
	private LocalDate incidentDate;

	@Column(name = "incident_description")
	private String incidentDescription;

	@Column(name = "damage_assessment")
	private String damageAssessment;

	@Column(name = "insurance_status_type")
	@Enumerated(EnumType.STRING)
	private InsuranceStatusType insuranceStatusType;

}

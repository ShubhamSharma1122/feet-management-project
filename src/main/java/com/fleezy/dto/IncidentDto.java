package com.fleezy.dto;

import java.io.Serializable;
import java.time.LocalDate;
import com.fleezy.constant.InsuranceStatusType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class IncidentDto implements Serializable {

	private static final long serialVersionUID = -3494671901178969689L;

	private Integer incidentId;

	@NotNull(message = "{incident.vehicleId.notnull}")
	private Integer vehicleId; // fk

	@NotNull(message = "{incident.driverId.notnull}")
	private Integer driverId; // fk

	@NotNull(message = "{incident.userId.notnull}")
	private Integer userId; // fk

	@NotNull(message = "{incident.incidentDate.notnull}")
	private LocalDate incidentDate;

	@NotBlank(message = "{incident.incidentDescription.notblank}")
	private String incidentDescription;

	@NotBlank(message = "{incident.damageAssessment.notblank}")
	private String damageAssessment;

	@NotNull(message = "{incident.insuranceStatusType.notnull}")
	private InsuranceStatusType insuranceStatusType;

}

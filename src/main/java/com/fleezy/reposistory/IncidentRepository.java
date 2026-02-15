package com.fleezy.reposistory;

import com.fleezy.constant.InsuranceStatusType;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.entity.Incident;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface IncidentRepository extends JpaRepository<Incident, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Incident i " +
            "SET i.incidentDate = :incidentDate, " +
            "    i.incidentDescription = :incidentDescription, " +
            "    i.damageAssessment = :damageAssessment, " +
            "    i.insuranceStatusType = :insuranceStatusType " +
            "WHERE i.incidentId = :incidentId")
    void updateIncident(Integer incidentId,
                       LocalDate incidentDate,
                       String incidentDescription,
                       String damageAssessment,
                       InsuranceStatusType insuranceStatusType);

}

package com.fleezy.reposistory;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.entity.Maintenance;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface MaintenanceReposistory extends JpaRepository<Maintenance, Integer> {


    @Modifying
    @Transactional
    @Query("UPDATE Maintenance m " +
            "SET m.serviceDate = :serviceDate, " +
            "    m.description = :description, " +
            "    m.cost = :cost, " +
            "    m.serviceProvider = :serviceProvider " +
            "WHERE m.maintenanceId = :maintenanceId")
    void updateMaintenance(Integer maintenanceId,
                          LocalDate serviceDate,
                          String description,
                          Double cost,
                          String serviceProvider);
	
	

}

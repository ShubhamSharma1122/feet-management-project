package com.fleezy.reposistory;

import com.fleezy.constant.TripStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.entity.Trip;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface TripRepository extends JpaRepository<Trip, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Trip t " +
            "SET t.startLocation = :startLocation, " +
            "    t.endLocation = :endLocation, " +
            "    t.totalDistance = :totalDistance, " +
            "    t.startDate = :startDate, " +
            "    t.endDate = :endDate, " +
            "    t.tripStatus = :tripStatus " +
            "WHERE t.tripId = :tripId")
    void updateTrip(Integer tripId,
                   String startLocation,
                   String endLocation,
                   Integer totalDistance,
                   LocalDateTime startDate,
                   LocalDateTime endDate,
                   TripStatus tripStatus);
	

}

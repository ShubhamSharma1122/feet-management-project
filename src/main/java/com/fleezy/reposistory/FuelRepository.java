package com.fleezy.reposistory;

import com.fleezy.constant.FuelType;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.entity.Fuel;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface FuelRepository extends JpaRepository<Fuel, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Fuel f " +
            "SET f.fuelRefillDate = :fuelRefillDate, " +
            "    f.fuelQuantity = :fuelQuantity, " +
            "    f.cost = :cost, " +
            "    f.fuelType = :fuelType " +
            "WHERE f.fuelId = :fuelId")
    int updateFuel(Integer fuelId,
                   LocalDate fuelRefillDate,
                   Double fuelQuantity,
                   Double cost,
                   FuelType fuelType);

}

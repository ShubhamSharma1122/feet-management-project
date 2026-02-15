package com.fleezy.reposistory;

import com.fleezy.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.entity.Vehicle;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Vehicle v SET " +
            "v.vehicleNo = :vehicleNo, " +
            "v.vehicleMake = :vehicleMake, " +
            "v.vehicleModel = :vehicleModel, " +
            "v.vehiclePurchaseYear = :vehiclePurchaseYear, " +
            "v.user = :user, " +
            "v.vehicleMileage = :vehicleMileage, " +
            "v.vehicleInsuranceExpiryDate = :vehicleInsuranceExpiryDate " +
            "WHERE v.vehicleId = :vehicleId")
    void updateVehicle(Integer vehicleId,
                      String vehicleNo,
                      String vehicleMake,
                      String vehicleModel,
                      Integer vehiclePurchaseYear,
                      User user,
                      Integer vehicleMileage,
                      String vehicleInsuranceExpiryDate);
	

}

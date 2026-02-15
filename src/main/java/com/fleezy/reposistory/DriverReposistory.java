package com.fleezy.reposistory;

import com.fleezy.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.entity.Driver;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;

public interface DriverReposistory extends JpaRepository<Driver,Integer> {


    @Modifying
    @Query("UPDATE Driver d " +
            "SET d.licenseNumber = :licenseNumber, " +
            "    d.licenseExpiryDate = :licenseExpiryDate, " +
            "    d.address = :address, " +
            "    d.age = :age, " +
            "    d.phoneNo = :phoneNo " +
            "WHERE d.driverId = :driverId")
    void updateDriver(Integer driverId,
                     String licenseNumber,
                     Date licenseExpiryDate,
                     String address,
                     Integer age,
                     String phoneNo);

    boolean existsByUser(User user);
}

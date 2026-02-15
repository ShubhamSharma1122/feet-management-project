package com.fleezy.service;

import com.fleezy.dto.VehicleDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestBody;

public interface VehicleService {

     void addVehicle(@Valid @RequestBody VehicleDto vehicleDto);
     Page<VehicleDto> showVehicles(Pageable pageable);
     void deleteVehicle(Integer id);
     void editVehicle(@Valid VehicleDto vehicleDto);
}

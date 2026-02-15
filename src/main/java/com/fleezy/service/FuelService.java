package com.fleezy.service;

import com.fleezy.dto.FuelDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FuelService {

     void addFuels(FuelDto fuelDto);
     Page<FuelDto> showFuels(Pageable pageable);
     void deleteFuel(Integer id);
     void editFuel( FuelDto fuelDto);
}
